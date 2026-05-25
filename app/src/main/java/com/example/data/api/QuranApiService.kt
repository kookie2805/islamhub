package com.example.data.api

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import java.util.concurrent.TimeUnit

// Model Response for Quran List API
data class QuranListResponse(
    val code: Int,
    val message: String,
    val data: List<ApiSurah>
)

data class ApiSurah(
    val nomor: Int,
    val nama: String,
    val namaLatin: String,
    val jumlahAyat: Int,
    val tempatTurun: String,
    val arti: String,
    val deskripsi: String
)

// Model Response for Quran Detail API
data class QuranDetailResponse(
    val code: Int,
    val message: String,
    val data: ApiSurahDetail
)

data class ApiSurahDetail(
    val nomor: Int,
    val nama: String,
    val namaLatin: String,
    val jumlahAyat: Int,
    val tempatTurun: String,
    val arti: String,
    val deskripsi: String,
    val ayat: List<ApiVerse>
)

data class ApiVerse(
    val nomorAyat: Int,
    val teksArab: String,
    val teksLatin: String,
    val teksIndonesia: String,
    val audio: Map<String, String>? // URL maps for audio recitations, e.g., "01", "02", etc.
)

interface QuranApiService {
    @GET("api/v2/surat")
    suspend fun getSurahList(): QuranListResponse

    @GET("api/v2/surat/{nomor}")
    suspend fun getSurahDetail(
        @Path("nomor") nomor: Int
    ): QuranDetailResponse

    companion object {
        private const val BASE_URL = "https://equran.id/"

        fun create(): QuranApiService {
            val logging = HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }
            val client = OkHttpClient.Builder()
                .addInterceptor(logging)
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .build()

            val moshi = Moshi.Builder()
                .add(KotlinJsonAdapterFactory())
                .build()

            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(MoshiConverterFactory.create(moshi))
                .build()
                .create(QuranApiService::class.java)
        }
    }
}
