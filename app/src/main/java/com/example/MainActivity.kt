package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.*
import com.example.ui.theme.MuslimDailyTheme
import com.example.viewmodel.MuslimViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: MuslimViewModel = viewModel()
            
            // Observe the theme selection settings
            val themeMode by viewModel.intentionalTheme.collectAsState()
            val useDarkTheme = when (themeMode) {
                1 -> false // Light Theme forced
                2 -> true  // Dark Theme forced
                else -> isSystemInDarkTheme() // Follow system
            }

            val onboardingDone by viewModel.onboardingCompleted.collectAsState()

            MuslimDailyTheme(darkTheme = useDarkTheme) {
                if (!onboardingDone) {
                    OnboardingScreen(viewModel = viewModel, modifier = Modifier.fillMaxSize())
                } else {
                    MainAppScaffold(viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
fun MainAppScaffold(viewModel: MuslimViewModel) {
    var activeTab by remember { mutableStateOf("Beranda") }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.primary,
                modifier = Modifier.testTag("bottom_navigation_bar")
            ) {
                NavigationBarItem(
                    selected = activeTab == "Beranda",
                    onClick = { activeTab = "Beranda" },
                    icon = { Icon(if (activeTab == "Beranda") Icons.Filled.Home else Icons.Outlined.Home, contentDescription = "Beranda") },
                    label = { Text("Beranda", fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                    ),
                    modifier = Modifier.testTag("tab_beranda_button")
                )
                NavigationBarItem(
                    selected = activeTab == "Quran",
                    onClick = { activeTab = "Quran" },
                    icon = { Icon(if (activeTab == "Quran") Icons.Filled.Book else Icons.Outlined.Book, contentDescription = "Qur'an") },
                    label = { Text("Qur'an", fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                    ),
                    modifier = Modifier.testTag("tab_quran_button")
                )
                NavigationBarItem(
                    selected = activeTab == "Sholat",
                    onClick = { activeTab = "Sholat" },
                    icon = { Icon(if (activeTab == "Sholat") Icons.Filled.CompassCalibration else Icons.Outlined.CompassCalibration, contentDescription = "Kiblat") },
                    label = { Text("Kiblat", fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                    ),
                    modifier = Modifier.testTag("tab_sholat_button")
                )
                NavigationBarItem(
                    selected = activeTab == "Doa",
                    onClick = { activeTab = "Doa" },
                    icon = { Icon(if (activeTab == "Doa") Icons.Filled.RadioButtonChecked else Icons.Outlined.RadioButtonChecked, contentDescription = "Doa") },
                    label = { Text("Doa & Dzikir", fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                    ),
                    modifier = Modifier.testTag("tab_doa_button")
                )
                NavigationBarItem(
                    selected = activeTab == "Profil",
                    onClick = { activeTab = "Profil" },
                    icon = { Icon(if (activeTab == "Profil") Icons.Filled.Person else Icons.Outlined.Person, contentDescription = "Profil") },
                    label = { Text("Profil", fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                    ),
                    modifier = Modifier.testTag("tab_profil_button")
                )
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Crossfade(
            targetState = activeTab,
            label = "tab_crossfade",
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) { tabState ->
            when (tabState) {
                "Beranda" -> BerandaScreen(
                    viewModel = viewModel,
                    onNavigateToTab = { navigatedTab -> activeTab = navigatedTab },
                    modifier = Modifier.fillMaxSize()
                )
                "Quran" -> QuranScreen(
                    viewModel = viewModel,
                    modifier = Modifier.fillMaxSize()
                )
                "Sholat" -> SholatScreen(
                    viewModel = viewModel,
                    modifier = Modifier.fillMaxSize()
                )
                "Doa" -> DoaScreen(
                    viewModel = viewModel,
                    modifier = Modifier.fillMaxSize()
                )
                "Profil" -> ProfilScreen(
                    viewModel = viewModel,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}
