package com.example.repository

import android.content.Context
import com.example.data.api.QuranApiService
import com.example.data.api.ApiSurah
import com.example.data.api.ApiVerse
import com.example.data.local.AppDatabase
import com.example.data.local.entity.CachedSurah
import com.example.data.local.entity.CachedVerse
import com.example.domain.model.Surah
import com.example.domain.model.Verse
import com.example.domain.model.QuranData
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class QuranRepository(private val context: Context) {

    private val apiService = QuranApiService.create()
    private val appDao = AppDatabase.getDatabase(context).appDao()

    // Observes Surah lists cached in Room
    val cachedSurahFlow: Flow<List<Surah>> = appDao.getAllCachedSurahs().map { cachedList ->
        if (cachedList.isEmpty()) {
            // If DB is empty, map the static QuranData surahs as first-time cache initialization candidate
            QuranData.surahs
        } else {
            cachedList.map { 
                Surah(
                    number = it.number,
                    name = it.name,
                    latinName = it.latinName,
                    translation = it.translation,
                    numberOfVerses = it.numberOfVerses,
                    revelationType = it.revelationType
                )
            }
        }
    }

    // Tries to sync Surah list from equran.id API, saving to local Room
    suspend fun syncSurahs(): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getSurahList()
            if (response.code == 200) {
                val cachedEntities = response.data.map { api ->
                    CachedSurah(
                        number = api.nomor,
                        name = api.nama,
                        latinName = api.namaLatin,
                        numberOfVerses = api.jumlahAyat,
                        revelationType = if (api.tempatTurun.lowercase().contains("mek") || api.tempatTurun.lowercase().contains("makkah")) "Makkiyah" else "Madaniyah",
                        translation = api.arti,
                        description = api.deskripsi
                    )
                }
                appDao.insertSurahs(cachedEntities)
                Result.success(Unit)
            } else {
                Result.failure(Exception("Gagal mengambil data dari server: ${response.message}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Tries to fetch verses from API, save to cache in Room, and return Flow of Verses
    fun getVersesFlow(surahNum: Int): Flow<List<Verse>> = flow {
        // First emit from room cached database
        val dbVerses = appDao.getCachedVersesForSurah(surahNum).first()
        if (dbVerses.isNotEmpty()) {
            emit(dbVerses.map { 
                Verse(it.verseNumber, it.arabicText, it.transliteration, it.translation)
            })
        } else {
            // Emits static fallback data initially to avoid empty screen
            emit(QuranData.getVersesForSurah(surahNum))
        }

        // Now hit network API to update
        try {
            val response = apiService.getSurahDetail(surahNum)
            if (response.code == 200) {
                val apiVerses = response.data.ayat
                val entities = apiVerses.map { api ->
                    CachedVerse(
                        surahNumber = surahNum,
                        verseNumber = api.nomorAyat,
                        arabicText = api.teksArab,
                        transliteration = api.teksLatin,
                        translation = api.teksIndonesia,
                        audioUrl = api.audio?.values?.firstOrNull() ?: ""
                    )
                }
                appDao.insertVerses(entities)
                
                // Read back updated verses from DB
                emit(entities.map { 
                    Verse(it.verseNumber, it.arabicText, it.transliteration, it.translation)
                })
            }
        } catch (e: Exception) {
            // Silent ignore network error and retain existing cached/mock list emitted above
        }
    }.flowOn(Dispatchers.IO)

    // Manual fetch detail with callback support for UI states
    suspend fun fetchSurahDetailDirect(surahNum: Int): Result<List<Verse>> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getSurahDetail(surahNum)
            if (response.code == 200) {
                val apiVerses = response.data.ayat
                val entities = apiVerses.map { api ->
                    CachedVerse(
                        surahNumber = surahNum,
                        verseNumber = api.nomorAyat,
                        arabicText = api.teksArab,
                        transliteration = api.teksLatin,
                        translation = api.teksIndonesia,
                        audioUrl = api.audio?.values?.firstOrNull() ?: ""
                    )
                }
                appDao.insertVerses(entities)
                Result.success(entities.map { 
                    Verse(it.verseNumber, it.arabicText, it.transliteration, it.translation)
                })
            } else {
                Result.failure(Exception("Gagal: ${response.message}"))
            }
        } catch (e: Exception) {
            // Try reading from cache Room
            val cached = appDao.getCachedVersesForSurah(surahNum).first()
            if (cached.isNotEmpty()) {
                Result.success(cached.map { 
                    Verse(it.verseNumber, it.arabicText, it.transliteration, it.translation)
                })
            } else {
                // Return static fallback
                val staticMock = QuranData.getVersesForSurah(surahNum)
                Result.success(staticMock)
            }
        }
    }
}
