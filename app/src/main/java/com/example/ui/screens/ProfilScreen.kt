package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.model.Article
import com.example.domain.model.IslamicArticles
import com.example.viewmodel.MuslimViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfilScreen(
    viewModel: MuslimViewModel,
    modifier: Modifier = Modifier
) {
    var profileTabSub by remember { mutableStateOf(0) } // 0 = Statistik & Catatan, 1 = Artikel Islami, 2 = Pengaturan

    val trackersList by viewModel.allTrackers.collectAsState()
    val notesList by viewModel.allNotes.collectAsState()

    val citySetting by viewModel.selectedCity.collectAsState()
    val methodSetting by viewModel.calculationMethod.collectAsState()
    val quranScaleSize by viewModel.quranFontSize.collectAsState()
    val appThemeMode by viewModel.intentionalTheme.collectAsState()

    val articles = remember { IslamicArticles.list }

    // Dialog for adding notes
    var showAddNoteDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Menu Pengguna", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimary) },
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
            // Tab Row
            TabRow(
                selectedTabIndex = profileTabSub,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.primary
            ) {
                Tab(
                    selected = profileTabSub == 0,
                    onClick = { profileTabSub = 0 },
                    text = { Text("Catatan & Stat", fontSize = 12.sp, fontWeight = FontWeight.Bold) }
                )
                Tab(
                    selected = profileTabSub == 1,
                    onClick = { profileTabSub = 1 },
                    text = { Text("Artikel Islami", fontSize = 12.sp, fontWeight = FontWeight.Bold) }
                )
                Tab(
                    selected = profileTabSub == 2,
                    onClick = { profileTabSub = 2 },
                    text = { Text("Pengaturan", fontSize = 12.sp, fontWeight = FontWeight.Bold) }
                )
            }

            when (profileTabSub) {
                0 -> {
                    // TAB 0: TRACKER STATS & LOCAL WRITTEN REFLECTIONS
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        contentPadding = PaddingValues(bottom = 24.dp)
                    ) {
                        // Streak count widget
                        item {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 16.dp),
                                shape = RoundedCornerShape(24.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(20.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(text = "Konsistensi Ibadah", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                                        Text(text = "MasyaAllah!", color = MaterialTheme.colorScheme.tertiary, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                                        Text(text = "Senantiasa berbenah menjadi Muslim yang lebih baik.", color = Color.White.copy(alpha = 0.9f), fontSize = 12.sp)
                                    }
                                    Box(
                                        modifier = Modifier
                                            .size(54.dp)
                                            .clip(CircleShape)
                                            .background(Color.White.copy(alpha = 0.15f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(Icons.Default.WorkspacePremium, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(32.dp))
                                    }
                                }
                            }
                        }

                        // Local Habits completion visualization bar charts
                        item {
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                elevation = CardDefaults.cardElevation(2.dp),
                                shape = RoundedCornerShape(20.dp)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(text = "Statistik Target Ibadah (Minggu Ini)", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.primary)
                                    Spacer(modifier = Modifier.height(12.dp))
                                    
                                    val completedDays = trackersList.filter {
                                        it.sholatDhuha || it.tahajud || it.bacaQuran || it.sedekah || it.istighfar
                                    }.size

                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(text = "Pencapaian:", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(text = "$completedDays Hari aktif", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.primary)
                                    }

                                    Spacer(modifier = Modifier.height(8.dp))
                                    // Simulated dynamic progress bar charts representing 5 habit segments
                                    Column {
                                        ProgressBarItem(label = "Sholat Dhuha", value = trackersList.filter { it.sholatDhuha }.size, max = 7)
                                        ProgressBarItem(label = "Sholat Tahajud", value = trackersList.filter { it.tahajud }.size, max = 7)
                                        ProgressBarItem(label = "Membaca Al-Qur'an", value = trackersList.filter { it.bacaQuran }.size, max = 7)
                                        ProgressBarItem(label = "Sedekah", value = trackersList.filter { it.sedekah }.size, max = 7)
                                        ProgressBarItem(label = "Dzikir & Istighfar", value = trackersList.filter { it.istighfar }.size, max = 7)
                                    }
                                }
                            }
                        }

                        // Written Reflections notepad list
                        item {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Catatan & Refleksi Spiritual",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                                Button(
                                    onClick = { showAddNoteDialog = true },
                                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.testTag("add_note_button")
                                ) {
                                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Tambah", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                        }

                        if (notesList.isEmpty()) {
                            item {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(24.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "Belum ada catatan refleksi.\nTekan 'Tambah' untuk menulis.",
                                        textAlign = TextAlign.Center,
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
                                    )
                                }
                            }
                        } else {
                            itemsIndexed(notesList) { _, note ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    shape = RoundedCornerShape(16.dp),
                                    elevation = CardDefaults.cardElevation(2.dp)
                                ) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = note.title,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 15.sp,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                            IconButton(onClick = { viewModel.deleteReflection(note.id) }) {
                                                Icon(Icons.Default.DeleteOutline, contentDescription = "Hapus", tint = Color.Red.copy(alpha = 0.6f))
                                            }
                                        }
                                        Text(
                                            text = note.dateString,
                                            fontSize = 10.sp,
                                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                                            modifier = Modifier.padding(bottom = 6.dp)
                                        )
                                        Text(
                                            text = note.content,
                                            fontSize = 13.sp,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                1 -> {
                    // TAB 1: CURATED ISLAMIC ARTICLES
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        itemsIndexed(articles) { _, article ->
                            ArticleCard(article = article)
                        }
                    }
                }

                2 -> {
                    // TAB 2: ADVANCED ADJUSTABLE SETTINGS PANEL
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        contentPadding = PaddingValues(bottom = 24.dp)
                    ) {
                        item {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                elevation = CardDefaults.cardElevation(2.dp),
                                shape = RoundedCornerShape(20.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(20.dp)) {
                                    Text(text = "Pengaturan Umum", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.primary)
                                    Spacer(modifier = Modifier.height(16.dp))

                                    // City selection Settings item
                                    Text(text = "Pilih Kota Jadwal Sholat", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                                    Spacer(modifier = Modifier.height(4.dp))
                                    var showCityDialogLocal by remember { mutableStateOf(false) }
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(MaterialTheme.colorScheme.background)
                                            .clickable { showCityDialogLocal = true }
                                            .padding(14.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(text = citySetting, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                            Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                                        }
                                    }

                                    if (showCityDialogLocal) {
                                        AlertDialog(
                                            onDismissRequest = { showCityDialogLocal = false },
                                            title = { Text("Ubah Kota") },
                                            text = {
                                                Column {
                                                    listOf("Jakarta", "Surabaya", "Bandung", "Medan", "Yogyakarta", "Makassar", "Palembang", "Denpasar").forEach { city ->
                                                        Row(
                                                            modifier = Modifier
                                                                .fillMaxWidth()
                                                                .clickable {
                                                                    viewModel.setCity(city)
                                                                    showCityDialogLocal = false
                                                                }
                                                                .padding(12.dp)
                                                        ) {
                                                            Text(text = city, fontWeight = FontWeight.Medium)
                                                        }
                                                    }
                                                }
                                            },
                                            confirmButton = {
                                                TextButton(onClick = { showCityDialogLocal = false }) {
                                                    Text("Batal")
                                                }
                                            }
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(16.dp))

                                    // Method Hisab selection
                                    Text(text = "Ubah Metode Hisab Sholat", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                                    Spacer(modifier = Modifier.height(4.dp))
                                    var showMethodDialogLocal by remember { mutableStateOf(false) }
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(MaterialTheme.colorScheme.background)
                                            .clickable { showMethodDialogLocal = true }
                                            .padding(14.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(text = methodSetting, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                            Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                                        }
                                    }

                                    if (showMethodDialogLocal) {
                                        AlertDialog(
                                            onDismissRequest = { showMethodDialogLocal = false },
                                            title = { Text("Pilih Standar Hisab") },
                                            text = {
                                                Column {
                                                    listOf("KEMENAG", "MWL", "ISNA", "Egypt").forEach { method ->
                                                        Row(
                                                            modifier = Modifier
                                                                .fillMaxWidth()
                                                                .clickable {
                                                                    viewModel.setCalculationMethod(method)
                                                                    showMethodDialogLocal = false
                                                                }
                                                                .padding(12.dp)
                                                        ) {
                                                            Text(text = method, fontWeight = FontWeight.Medium)
                                                        }
                                                    }
                                                }
                                            },
                                            confirmButton = {
                                                TextButton(onClick = { showMethodDialogLocal = false }) {
                                                    Text("Batal")
                                                }
                                            }
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(16.dp))

                                    // Font size scaler Settings item
                                    Text(text = "Ukuran Font Teks Al-Qur'an (Skala: ${quranScaleSize}x)", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                                    Slider(
                                        value = quranScaleSize,
                                        onValueChange = { viewModel.updateFontSize(it) },
                                        valueRange = 1.0f..1.5f,
                                        steps = 4,
                                        colors = SliderDefaults.colors(
                                            activeTrackColor = MaterialTheme.colorScheme.primary,
                                            thumbColor = MaterialTheme.colorScheme.tertiary
                                        ),
                                        modifier = Modifier.fillMaxWidth()
                                    )

                                    Spacer(modifier = Modifier.height(12.dp))

                                    // Theme Settings item
                                    Text(text = "Tema Aplikasi", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        ThemePill(label = "Sistem", isActive = appThemeMode == 0, onClick = { viewModel.updateTheme(0) })
                                        ThemePill(label = "Terang", isActive = appThemeMode == 1, onClick = { viewModel.updateTheme(1) })
                                        ThemePill(label = "Gelap", isActive = appThemeMode == 2, onClick = { viewModel.updateTheme(2) })
                                    }

                                    Spacer(modifier = Modifier.height(24.dp))
                                    Divider(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f))
                                    Spacer(modifier = Modifier.height(20.dp))

                                    Text(text = "Ubah Profil Pengguna", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.primary)
                                    Spacer(modifier = Modifier.height(16.dp))

                                    val currentName by viewModel.userName.collectAsState()
                                    val currentTarget by viewModel.targetQuran.collectAsState()
                                    var editedName by remember(currentName) { mutableStateOf(currentName) }
                                    var editedTarget by remember(currentTarget) { mutableStateOf(currentTarget) }

                                    Text(text = "Nama Lengkap Anda", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                                    Spacer(modifier = Modifier.height(4.dp))
                                    OutlinedTextField(
                                        value = editedName,
                                        onValueChange = { 
                                            editedName = it
                                            viewModel.editProfile(it, editedTarget)
                                        },
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                                            unfocusedBorderColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f)
                                        ),
                                        singleLine = true,
                                        modifier = Modifier.fillMaxWidth().testTag("profile_name_edit_input")
                                    )

                                    Spacer(modifier = Modifier.height(16.dp))

                                    Text(text = "Target Hafalan/Bacaan Harian ($editedTarget Ayat)", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                                    Slider(
                                        value = editedTarget.toFloat(),
                                        onValueChange = { 
                                            val nv = it.toInt()
                                            editedTarget = nv
                                            viewModel.editProfile(editedName, nv)
                                        },
                                        valueRange = 5f..50f,
                                        steps = 9,
                                        colors = SliderDefaults.colors(
                                            activeTrackColor = MaterialTheme.colorScheme.primary,
                                            thumbColor = MaterialTheme.colorScheme.tertiary
                                        ),
                                        modifier = Modifier.fillMaxWidth()
                                    )

                                    Spacer(modifier = Modifier.height(28.dp))
                                    
                                    Button(
                                        onClick = { viewModel.logoutUser() },
                                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(50.dp)
                                            .testTag("logout_button")
                                    ) {
                                        Icon(Icons.Default.Logout, contentDescription = "Log Out", tint = Color.White)
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text("Keluar dari Akun", fontWeight = FontWeight.Bold, color = Color.White)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Modal dialog to Add Catatan/Notes
    if (showAddNoteDialog) {
        var noteTitle by remember { mutableStateOf("") }
        var noteContent by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = { showAddNoteDialog = false },
            title = { Text("Tulis Refleksi Spiritual", fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    OutlinedTextField(
                        value = noteTitle,
                        onValueChange = { noteTitle = it },
                        label = { Text("Judul Catatan") },
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = MaterialTheme.colorScheme.primary),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("note_title_input")
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = noteContent,
                        onValueChange = { noteContent = it },
                        label = { Text("Isi Refleksi") },
                        minLines = 3,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = MaterialTheme.colorScheme.primary),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("note_content_input")
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.addReflection(noteTitle, noteContent)
                        showAddNoteDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    modifier = Modifier.testTag("note_confirm_button")
                ) {
                    Text("Simpan")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddNoteDialog = false }) {
                    Text("Batal")
                }
            }
        )
    }
}

@Composable
fun ProgressBarItem(
    label: String,
    value: Int,
    max: Int
) {
    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
            Text(text = "$value/$max kali", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        }
        Spacer(modifier = Modifier.height(4.dp))
        val progress = if (max > 0) value.toFloat() / max.toFloat() else 0f
        LinearProgressIndicator(
            progress = progress,
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp)),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
        )
    }
}

@Composable
fun ArticleCard(article: Article) {
    var isExpanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { isExpanded = !isExpanded },
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(2.dp),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = article.category,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = article.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Icon(
                    imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (isExpanded) article.content else article.excerpt,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                lineHeight = 18.sp
            )

            if (isExpanded) {
                Spacer(modifier = Modifier.height(10.dp))
                Divider(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Ditulis oleh: ${article.author}",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
fun ThemePill(
    label: String,
    isActive: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .width(82.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(
                if (isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.background
            )
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = if (isActive) Color.White else MaterialTheme.colorScheme.onSurface
        )
    }
}
