package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.usecase.SalatCalculator
import com.example.viewmodel.MuslimViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingScreen(
    viewModel: MuslimViewModel,
    modifier: Modifier = Modifier
) {
    var step by remember { mutableStateOf(1) }
    var selectedCityLocal by remember { mutableStateOf("Jakarta") }
    var selectedMethodLocal by remember { mutableStateOf("KEMENAG") }

    val cities = SalatCalculator.cityCoordinates.keys.toList()
    val methods = listOf(
        Pair("KEMENAG", "Standard Kemenag RI"),
        Pair("MWL", "Muslim World League"),
        Pair("ISNA", "Islamic Soc. of North America"),
        Pair("Egypt", "Egyptian General Survey")
    )

    var showCityMenu by remember { mutableStateOf(false) }
    var showMethodMenu by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 80.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Visual Top Accent (Islamic Geometric Emblem representation)
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(24.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "☪",
                    fontSize = 54.sp,
                    color = MaterialTheme.colorScheme.tertiary,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            AnimatedContent(
                targetState = step,
                transitionSpec = {
                    fadeIn() togetherWith fadeOut()
                },
                label = "step_animation"
            ) { currentStep ->
                when (currentStep) {
                    1 -> {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "Selamat Datang di\nMuslim Daily",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                textAlign = TextAlign.Center,
                                lineHeight = 36.sp
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "Aplikasi Islami modern yang bersih dan bebas iklan untuk membantu menyempurnakan ibadah harian Anda.",
                                fontSize = 16.sp,
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(horizontal = 8.dp)
                            )
                        }
                    }
                    2 -> {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "Pilih Lokasi Kota Anda",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "Jadwal sholat otomatis akan disesuaikan berdasarkan lokasi kota yang Anda pilih di bawah ini.",
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(28.dp))

                            // City Picker Box Menu
                            ExposedDropdownMenuBox(
                                expanded = showCityMenu,
                                onExpandedChange = { showCityMenu = !showCityMenu }
                            ) {
                                OutlinedTextField(
                                    value = selectedCityLocal,
                                    onValueChange = {},
                                    readOnly = true,
                                    label = { Text("Pilih Kota Anda") },
                                    leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
                                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showCityMenu) },
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                                        unfocusedBorderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)
                                    ),
                                    modifier = Modifier
                                        .menuAnchor()
                                        .fillMaxWidth()
                                )
                                ExposedDropdownMenu(
                                    expanded = showCityMenu,
                                    onDismissRequest = { showCityMenu = false }
                                ) {
                                    cities.forEach { city ->
                                        DropdownMenuItem(
                                            text = { Text(city) },
                                            onClick = {
                                                selectedCityLocal = city
                                                showCityMenu = false
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                    3 -> {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "Metode Perhitungan Hisab",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "Pilih standar hisab perhitungan waktu sholat yang ingin Anda gunakan.",
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(28.dp))

                            ExposedDropdownMenuBox(
                                expanded = showMethodMenu,
                                onExpandedChange = { showMethodMenu = !showMethodMenu }
                            ) {
                                OutlinedTextField(
                                    value = methods.find { it.first == selectedMethodLocal }?.second ?: selectedMethodLocal,
                                    onValueChange = {},
                                    readOnly = true,
                                    label = { Text("Metode Hisab") },
                                    leadingIcon = { Icon(Icons.Default.NotificationsActive, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
                                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showMethodMenu) },
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                                        unfocusedBorderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)
                                    ),
                                    modifier = Modifier
                                        .menuAnchor()
                                        .fillMaxWidth()
                                )
                                ExposedDropdownMenu(
                                    expanded = showMethodMenu,
                                    onDismissRequest = { showMethodMenu = false }
                                ) {
                                    methods.forEach { methodPair ->
                                        DropdownMenuItem(
                                            text = { Text(methodPair.second) },
                                            onClick = {
                                                selectedMethodLocal = methodPair.first
                                                showMethodMenu = false
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Forward Action Buttons Panel at bottom of container
        Button(
            onClick = {
                if (step < 3) {
                    step++
                } else {
                    viewModel.completeOnboarding(selectedCityLocal, selectedMethodLocal)
                }
            },
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .align(Alignment.BottomCenter)
                .testTag("onboarding_continue_button")
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = if (step == 3) "Mulai Muslim Daily" else "Lanjutkan",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(Icons.Default.ChevronRight, contentDescription = null)
            }
        }
    }
}
