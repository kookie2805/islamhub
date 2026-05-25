package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.model.Surah
import com.example.domain.model.Verse
import com.example.domain.model.QuranData
import com.example.viewmodel.MuslimViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuranScreen(
    viewModel: MuslimViewModel,
    modifier: Modifier = Modifier
) {
    val searchVal by viewModel.searchQuery.collectAsState()
    val surahsList by viewModel.filteredSurahs.collectAsState()
    val selectedSurah by viewModel.selectedSurah.collectAsState()
    val versesList by viewModel.selectedSurahVerses.collectAsState()

    val isPlaying by viewModel.isAudioPlaying.collectAsState()
    val playingVerseIndex by viewModel.audioVerseIndex.collectAsState()

    val bookmarkList by viewModel.allBookmarks.collectAsState()
    val quranScaleSize by viewModel.quranFontSize.collectAsState()
    val quranLoading by viewModel.quranLoading.collectAsState()
    val quranError by viewModel.quranError.collectAsState()

    var activeTabSub by remember { mutableStateOf(0) } // 0 = Surah, 1 = Bookmark

    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    // Smoothly auto-scroll when audio simulation moves to the next verse
    LaunchedEffect(playingVerseIndex) {
        if (isPlaying && selectedSurah != null) {
            coroutineScope.launch {
                listState.animateScrollToItem(playingVerseIndex)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (selectedSurah != null) selectedSurah!!.latinName else "Al-Qur'an 30 Juz",
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                },
                navigationIcon = {
                    if (selectedSurah != null) {
                        IconButton(onClick = { viewModel.selectSurah(null) }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Kembali", tint = MaterialTheme.colorScheme.onPrimary)
                        }
                    } else {
                        Icon(
                            imageVector = Icons.Default.Book,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.padding(start = 12.dp)
                        )
                    }
                },
                actions = {
                    if (selectedSurah != null) {
                        // Quick audio play toggle
                        IconButton(onClick = { viewModel.toggleAudio() }) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Default.PauseCircleFilled else Icons.Default.PlayCircleFilled,
                                contentDescription = "Play Murottal",
                                tint = MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            if (selectedSurah == null) {
                // Primary Quran browsing page tabs
                TabRow(
                    selectedTabIndex = activeTabSub,
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.primary
                ) {
                    Tab(
                        selected = activeTabSub == 0,
                        onClick = { activeTabSub = 0 },
                        text = { Text("Daftar Surah", fontWeight = FontWeight.Bold) }
                    )
                    Tab(
                        selected = activeTabSub == 1,
                        onClick = { activeTabSub = 1 },
                        text = { Text("Bookmark Saya", fontWeight = FontWeight.Bold) }
                    )
                }

                if (activeTabSub == 0) {
                    // Search Bar
                    OutlinedTextField(
                        value = searchVal,
                        onValueChange = { viewModel.updateSearchQuery(it) },
                        placeholder = { Text("Cari surah...") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                        trailingIcon = {
                            if (searchVal.isNotBlank()) {
                                IconButton(onClick = { viewModel.updateSearchQuery("") }) {
                                    Icon(Icons.Default.Clear, contentDescription = "Hapus")
                                }
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .testTag("quran_search_field")
                    )

                    // Surah list view
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp),
                        contentPadding = PaddingValues(bottom = 24.dp)
                    ) {
                        itemsIndexed(surahsList) { _, surah ->
                            SurahListItem(
                                surah = surah,
                                onClick = { viewModel.selectSurah(surah) }
                            )
                        }
                    }
                } else {
                    // Bookmarked items list view
                    if (bookmarkList.isEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Default.Book, contentDescription = null, modifier = Modifier.size(64.dp), tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    text = "Belum Ada Bookmark",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.7f)
                                )
                                Text(
                                    text = "Tekan tombol bookmark pada ayat Quran untuk menyimpannya di sini.",
                                    fontSize = 13.sp,
                                    textAlign = TextAlign.Center,
                                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                                )
                            }
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp)
                        ) {
                            itemsIndexed(bookmarkList) { _, bookmark ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp)
                                        .clickable {
                                            // auto open parent surah
                                            val sur = QuranData.surahs.find { it.number == bookmark.surahNumber }
                                            viewModel.selectSurah(sur)
                                        },
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    elevation = CardDefaults.cardElevation(2.dp)
                                ) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "${bookmark.surahName} (Ayat ${bookmark.verseNumber})",
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.primary,
                                                fontSize = 14.sp
                                            )
                                            IconButton(
                                                onClick = {
                                                    viewModel.toggleBookmark(
                                                        bookmark.surahNumber,
                                                        bookmark.surahName,
                                                        Verse(bookmark.verseNumber, bookmark.arabicText, "", bookmark.translation)
                                                    )
                                                }
                                            ) {
                                                Icon(Icons.Default.Bookmark, contentDescription = "Hapus", tint = MaterialTheme.colorScheme.tertiary)
                                            }
                                        }
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(
                                            text = bookmark.arabicText,
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary,
                                            textAlign = TextAlign.End,
                                            modifier = Modifier.fillMaxWidth()
                                        )
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = bookmark.translation,
                                            fontSize = 12.sp,
                                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                // Surah Read Screen Page
                Box(
                    modifier = Modifier.fillMaxSize()
                ) {
                    when {
                        quranLoading && versesList.isEmpty() -> {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                                    Spacer(modifier = Modifier.height(16.dp))
                                    Text(
                                        text = "Memuat ayat Al-Qur'an secara real-time...",
                                        fontSize = 14.sp,
                                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                                    )
                                }
                            }
                        }
                        quranError != null -> {
                            Box(
                                modifier = Modifier.fillMaxSize().padding(24.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = "Koneksi Terganggu",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp,
                                        color = MaterialTheme.colorScheme.error,
                                        textAlign = TextAlign.Center
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = quranError ?: "Gagal memuat detail ayat.",
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                                        textAlign = TextAlign.Center
                                    )
                                    Spacer(modifier = Modifier.height(24.dp))
                                    Button(
                                        onClick = { viewModel.retrySurahDetail() },
                                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                                    ) {
                                        Text("Coba Lagi", fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                        else -> {
                            LazyColumn(
                                state = listState,
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(top = 16.dp, bottom = 80.dp)
                            ) {
                                // Basmalah on top of surah (exclude Al-Fatihah/At-Tawbah for simplicity)
                                if (selectedSurah!!.number != 1 && selectedSurah!!.number != 9) {
                                    item {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 16.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                                                fontSize = 22.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                    }
                                }

                                itemsIndexed(versesList) { index, verse ->
                                    val isCurrentAudioVerse = isPlaying && index == playingVerseIndex
                                    val isThisBookmarked = bookmarkList.any { it.surahNumber == selectedSurah!!.number && it.verseNumber == verse.number }

                                    VerseReadRow(
                                        verse = verse,
                                        isPlayingHighlight = isCurrentAudioVerse,
                                        isBookmarked = isThisBookmarked,
                                        quranTextScale = quranScaleSize,
                                        onPlayClick = { viewModel.playSpecificVerse(index) },
                                        onBookmarkToggle = { viewModel.toggleBookmark(selectedSurah!!.number, selectedSurah!!.latinName, verse) }
                                    )
                                }
                            }
                        }
                    }

                    // Floating Audio Progress bar at bottom
                    if (isPlaying) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(5.dp)
                                .align(Alignment.BottomCenter)
                                .background(MaterialTheme.colorScheme.tertiary.copy(alpha = 0.3f))
                        ) {
                            val activePercent = (playingVerseIndex.toFloat() / versesList.size.toFloat()).coerceIn(0f, 1f)
                            Box(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .fillMaxWidth(activePercent)
                                    .background(MaterialTheme.colorScheme.tertiary)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SurahListItem(
    surah: Surah,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Gold Geometric Number frame representing Islamic emblem
        Box(
            modifier = Modifier
                .size(40.dp)
                .border(2.dp, MaterialTheme.colorScheme.tertiary, CircleShape)
                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.05f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "${surah.number}",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.ExtraBold
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = surah.latinName,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = surah.revelationType,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.width(6.dp))
                Box(modifier = Modifier.size(3.dp).background(Color.Gray, CircleShape))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "${surah.numberOfVerses} Ayat",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                )
            }
        }

        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = surah.name,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = surah.translation,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
            )
        }
    }
    Divider(color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f))
}

@Composable
fun VerseReadRow(
    verse: Verse,
    isPlayingHighlight: Boolean,
    isBookmarked: Boolean,
    quranTextScale: Float,
    onPlayClick: () -> Unit,
    onBookmarkToggle: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                if (isPlayingHighlight) MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)
                else Color.Transparent
            )
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        // Arabic Header bar inside Row containing controls
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.03f))
                .padding(horizontal = 12.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Verse ID
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "${verse.number}", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }

            // Controls on right
            Row {
                IconButton(onClick = onPlayClick, modifier = Modifier.size(32.dp)) {
                    Icon(
                        imageVector = if (isPlayingHighlight) Icons.Default.PauseCircle else Icons.Default.PlayArrow,
                        contentDescription = "Murottal",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(onClick = onBookmarkToggle, modifier = Modifier.size(32.dp)) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                        contentDescription = "Simpan",
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Large Premium Arabic Script Text (size adjusts with preferences scale multiplier!)
        val arabicBaseSize = 25.sp
        val translatedBaseSize = 13.sp

        Text(
            text = verse.text,
            fontSize = (arabicBaseSize.value * quranTextScale).sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.End,
            modifier = Modifier.fillMaxWidth(),
            lineHeight = (arabicBaseSize.value * quranTextScale * 1.6).sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Pronunciation / Latin transliterations
        if (verse.transliteration.isNotBlank()) {
            Text(
                text = verse.transliteration,
                fontSize = (translatedBaseSize.value * quranTextScale * 0.9).sp,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                lineHeight = (translatedBaseSize.value * quranTextScale * 1.3).sp
            )
            Spacer(modifier = Modifier.height(4.dp))
        }

        // Bahasa Translation
        Text(
            text = verse.translation,
            fontSize = (translatedBaseSize.value * quranTextScale).sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f),
            lineHeight = (translatedBaseSize.value * quranTextScale * 1.4).sp
        )

        Spacer(modifier = Modifier.height(16.dp))
        Divider(color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f))
    }
}
