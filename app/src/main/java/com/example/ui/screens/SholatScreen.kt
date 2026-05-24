package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.viewmodel.MuslimViewModel
import java.util.Calendar
import kotlin.math.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SholatScreen(
    viewModel: MuslimViewModel,
    modifier: Modifier = Modifier
) {
    val activeCity by viewModel.selectedCity.collectAsState()
    val schedule by viewModel.salatTimes.collectAsState()
    val calendar = remember { Calendar.getInstance() }

    val azimuth by viewModel.azimuth.collectAsState()
    val qiblaAngle by viewModel.qiblaAngle.collectAsState()

    // Notification states matching UserPreferences
    val alarmSubuh by viewModel.notificationSubuh.collectAsState()
    val alarmDzuhur by viewModel.notificationDzuhur.collectAsState()
    val alarmAshar by viewModel.notificationAshar.collectAsState()
    val alarmMaghrib by viewModel.notificationMaghrib.collectAsState()
    val alarmIsya by viewModel.notificationIsya.collectAsState()

    var showCompassTab by remember { mutableStateOf(false) } // false = Schedule, true = Compass

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Waktu Sholat & Kiblat", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimary) },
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
            // Secondary Subtabs bar inside Salat screen
            TabRow(
                selectedTabIndex = if (showCompassTab) 1 else 0,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.primary
            ) {
                Tab(
                    selected = !showCompassTab,
                    onClick = { showCompassTab = false },
                    text = { Text("Jadwal Sholat", fontWeight = FontWeight.Bold) }
                )
                Tab(
                    selected = showCompassTab,
                    onClick = { showCompassTab = true },
                    text = { Text("Kompas Kiblat", fontWeight = FontWeight.Bold) }
                )
            }

            if (!showCompassTab) {
                // SALAT JADWAL TAB
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    item {
                        // Title widget on selected location
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.05f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 16.dp),
                            shape = RoundedCornerShape(16.dp),
                            elevation = CardDefaults.cardElevation(0.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.LocationCity, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text(text = "Kota Terpilih", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                                        Text(text = activeCity, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                    }
                                }
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Text(
                                        text = "Hari Ini",
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        }
                    }

                    // Schedule Rows
                    item {
                        SalatTimeRow(
                            name = "Subuh",
                            time = schedule.subuh,
                            isAlarmOn = alarmSubuh,
                            onAlarmToggle = { viewModel.toggleNotification("subuh", !alarmSubuh) }
                        )
                        SalatTimeRow(
                            name = "Syuruq (Sunrise)",
                            time = schedule.syuruq,
                            isAlarmOn = false, // non actionable sun-up
                            onAlarmToggle = {},
                            hasToggle = false
                        )
                        SalatTimeRow(
                            name = "Dzuhur",
                            time = schedule.dzuhur,
                            isAlarmOn = alarmDzuhur,
                            onAlarmToggle = { viewModel.toggleNotification("dzuhur", !alarmDzuhur) }
                        )
                        SalatTimeRow(
                            name = "Ashar",
                            time = schedule.ashar,
                            isAlarmOn = alarmAshar,
                            onAlarmToggle = { viewModel.toggleNotification("ashar", !alarmAshar) }
                        )
                        SalatTimeRow(
                            name = "Maghrib",
                            time = schedule.maghrib,
                            isAlarmOn = alarmMaghrib,
                            onAlarmToggle = { viewModel.toggleNotification("maghrib", !alarmMaghrib) }
                        )
                        SalatTimeRow(
                            name = "Isya",
                            time = schedule.isya,
                            isAlarmOn = alarmIsya,
                            onAlarmToggle = { viewModel.toggleNotification("isya", !alarmIsya) }
                        )
                    }

                    item {
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Jadwal salat otomatis dihitung secara lokal di perangkat Anda menggunakan algoritma terverifikasi standar nasional Indonesia.",
                            fontSize = 12.sp,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                    }
                }
            } else {
                // KOMPAS KIBLAT TAB
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Arah Kiblat",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Posisikan ponsel Anda sejajar / datar di atas telapak tangan untuk keakurasian kompas maksimal.",
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    val activePrimaryColor = MaterialTheme.colorScheme.primary
                    val activeGoldColor = MaterialTheme.colorScheme.tertiary

                    // THE INTERACTIVE DESIGN CANVAS COMPASS WIDGET
                    Box(
                        modifier = Modifier
                            .size(260.dp)
                            .border(6.dp, activePrimaryColor, CircleShape)
                            .background(MaterialTheme.colorScheme.surface, CircleShape)
                            .testTag("qibla_compass_canvas_container"),
                        contentAlignment = Alignment.Center
                    ) {
                        // Rotation of Canvas represents negative azimuth, rotating North back to physical North
                        Canvas(
                            modifier = Modifier
                                .fillMaxSize()
                                .rotate(-azimuth)
                        ) {
                            val centerX = size.width / 2f
                            val centerY = size.height / 2f
                            val radius = size.width / 2f - 20f

                            // Draw Compass Outer dial markers (N, S, E, W)
                            drawCircle(
                                color = activePrimaryColor.copy(alpha = 0.15f),
                                radius = radius,
                                center = Offset(centerX, centerY),
                                style = androidx.compose.ui.graphics.drawscope.Stroke(width = 2f)
                            )

                            // Cardinal Labels rotating with card
                            // N (North) at 0 deg, S at 180 deg, E at 90 deg, W at 270 deg
                            val textPaint = android.graphics.Paint().apply {
                                color = android.graphics.Color.GREEN
                                textSize = 32f
                                isFakeBoldText = true
                                textAlign = android.graphics.Paint.Align.CENTER
                            }

                            // Let's paint simple guidelines mathematically
                            // Line representing N-S axis
                            drawLine(
                                color = activePrimaryColor.copy(alpha = 0.2f),
                                start = Offset(centerX, centerY - radius + 10f),
                                end = Offset(centerX, centerY + radius - 10f),
                                strokeWidth = 3f
                            )
                            // Line representing E-W axis
                            drawLine(
                                color = activePrimaryColor.copy(alpha = 0.2f),
                                start = Offset(centerX - radius + 10f, centerY),
                                end = Offset(centerX + radius - 10f, centerY),
                                strokeWidth = 3f
                            )

                            // Let's draw critical indicators (little pointers on circumference)
                            drawCircle(
                                color = Color.Red,
                                radius = 6f,
                                center = Offset(centerX, centerY - radius) // North index
                            )

                            // DRAW THE KAABA POINTER (Qibla Needle pointing at qiblaAngle!)
                            // We rotate drawing scope by the actual calculated Mecca bearing angle
                            rotate(qiblaAngle, pivot = Offset(centerX, centerY)) {
                                // Double arrow needle styled with Gold and Emerald
                                val pathGold = Path().apply {
                                    moveTo(centerX, centerY - radius + 25f) // Tip pointing to Kaaba
                                    lineTo(centerX - 14f, centerY)          // Wide left side
                                    lineTo(centerX, centerY + 30f)           // Center bottom
                                    close()
                                }
                                val pathGreen = Path().apply {
                                    moveTo(centerX, centerY - radius + 25f) // Tip pointing to Kaaba
                                    lineTo(centerX + 14f, centerY)          // Wide right side
                                    lineTo(centerX, centerY + 30f)           // Center bottom
                                    close()
                                }

                                drawPath(path = pathGold, color = activeGoldColor)
                                drawPath(path = pathGreen, color = activePrimaryColor)

                                // Gold center hub
                                drawCircle(
                                    color = activeGoldColor,
                                    radius = 12f,
                                    center = Offset(centerX, centerY),
                                    style = androidx.compose.ui.graphics.drawscope.Fill
                                )
                                drawCircle(
                                    color = activePrimaryColor,
                                    radius = 6f,
                                    center = Offset(centerX, centerY),
                                    style = androidx.compose.ui.graphics.drawscope.Fill
                                )
                            }
                        }

                        // Central core HUD overlay showing standard numeric bearing degree
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier
                                .size(90.dp)
                                .clip(CircleShape)
                                .background(activePrimaryColor.copy(alpha = 0.08f))
                        ) {
                            Text(
                                text = "KIBLAT",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = activePrimaryColor
                            )
                            Text(
                                text = "${qiblaAngle.toInt()}°",
                                fontSize = 22.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = activeGoldColor
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // Angle HUD readings card
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(2.dp),
                        modifier = Modifier.width(260.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(text = "Derajat Ka'bah", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                                Text(text = "${qiblaAngle.toInt()}°", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = activeGoldColor)
                            }
                            Box(modifier = Modifier
                                .width(1.dp)
                                .height(32.dp)
                                .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f))
                            )
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(text = "Orientasi Anda", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                                Text(text = "${azimuth.toInt()}°", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = activePrimaryColor)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SalatTimeRow(
    name: String,
    time: String,
    isAlarmOn: Boolean,
    onAlarmToggle: (Boolean) -> Unit,
    hasToggle: Boolean = true
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(1.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Icon representing prayer relative to times
                val icon = when (name) {
                    "Subuh" -> Icons.Default.Brightness3
                    "Syuruq (Sunrise)" -> Icons.Default.WbSunny
                    "Dzuhur" -> Icons.Default.LightMode
                    "Ashar" -> Icons.Default.Cloud
                    "Maghrib" -> Icons.Default.NightsStay
                    else -> Icons.Default.Bedtime
                }
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = time,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp,
                    color = MaterialTheme.colorScheme.primary
                )
                if (hasToggle) {
                    Spacer(modifier = Modifier.width(12.dp))
                    IconButton(onClick = { onAlarmToggle(!isAlarmOn) }) {
                        Icon(
                            imageVector = if (isAlarmOn) Icons.Default.NotificationsActive else Icons.Default.NotificationsOff,
                            contentDescription = "Notifikasi",
                            tint = if (isAlarmOn) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.25f)
                        )
                    }
                }
            }
        }
    }
}
