package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.*
import com.example.ui.theme.MuslimDailyTheme
import com.example.viewmodel.MuslimViewModel
import kotlinx.coroutines.flow.first

enum class AppRoute {
    Splash,
    Onboarding,
    Login,
    Register,
    MainApp
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: MuslimViewModel = viewModel()
            
            val themeMode by viewModel.intentionalTheme.collectAsState()
            val useDarkTheme = when (themeMode) {
                1 -> false 
                2 -> true  
                else -> isSystemInDarkTheme() 
            }

            val onboardingDone by viewModel.onboardingCompleted.collectAsState()
            val isLoggedIn by viewModel.isLoggedIn.collectAsState()

            var currentRoute by remember { mutableStateOf(AppRoute.Splash) }

            // Reactive automatic route updates when authentication status shifts
            LaunchedEffect(isLoggedIn, onboardingDone) {
                if (currentRoute != AppRoute.Splash) {
                    if (!onboardingDone) {
                        currentRoute = AppRoute.Onboarding
                    } else {
                        currentRoute = if (isLoggedIn) AppRoute.MainApp else AppRoute.Login
                    }
                }
            }

            MuslimDailyTheme(darkTheme = useDarkTheme) {
                Surface(
                    color = MaterialTheme.colorScheme.background,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Crossfade(
                        targetState = currentRoute,
                        label = "app_root_navigation_crossfade",
                        animationSpec = tween(500)
                    ) { targetRoute ->
                        when (targetRoute) {
                            AppRoute.Splash -> {
                                SplashScreen(
                                    viewModel = viewModel,
                                    onNavigateNext = { loggedIn ->
                                        if (!onboardingDone) {
                                            currentRoute = AppRoute.Onboarding
                                        } else {
                                            currentRoute = if (loggedIn) AppRoute.MainApp else AppRoute.Login
                                        }
                                    },
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            AppRoute.Onboarding -> {
                                OnboardingScreen(
                                    viewModel = viewModel,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            AppRoute.Login -> {
                                LoginScreen(
                                    viewModel = viewModel,
                                    onNavigateToRegister = { currentRoute = AppRoute.Register },
                                    onLoginSuccess = { currentRoute = AppRoute.MainApp },
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            AppRoute.Register -> {
                                RegisterScreen(
                                    viewModel = viewModel,
                                    onNavigateToLogin = { currentRoute = AppRoute.Login },
                                    onRegisterSuccess = { currentRoute = AppRoute.MainApp },
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            AppRoute.MainApp -> {
                                MainAppScaffold(
                                    viewModel = viewModel,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MainAppScaffold(
    viewModel: MuslimViewModel,
    modifier: Modifier = Modifier
) {
    var activeTab by remember { mutableStateOf("Beranda") }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Main Screen Viewport
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 84.dp) // Offset for floating navigation bar
        ) {
            Crossfade(
                targetState = activeTab,
                label = "main_screen_tabs_crossfade",
                animationSpec = tween(350),
                modifier = Modifier.fillMaxSize()
            ) { tab ->
                when (tab) {
                    "Beranda" -> BerandaScreen(
                        viewModel = viewModel,
                        onNavigateToTab = { target -> activeTab = target },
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

        // Custom Floating Glassmorphic Pill Bottom Navigation Bar
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 20.dp, vertical = 16.dp)
                .fillMaxWidth()
                .height(68.dp)
                .clip(RoundedCornerShape(32.dp))
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                            MaterialTheme.colorScheme.surface.copy(alpha = 0.95f)
                        )
                    )
                )
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(32.dp)
                )
                .testTag("bottom_navigation_bar"),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Navigation items declarations
                val navigationTabs = listOf(
                    NavigationTabItem("Beranda", Icons.Filled.Home, Icons.Outlined.Home, "tab_beranda_button"),
                    NavigationTabItem("Quran", Icons.Filled.Book, Icons.Outlined.Book, "tab_quran_button"),
                    NavigationTabItem("Sholat", Icons.Filled.CompassCalibration, Icons.Outlined.CompassCalibration, "tab_sholat_button"),
                    NavigationTabItem("Doa", Icons.Filled.EmojiPeople, Icons.Outlined.EmojiPeople, "tab_doa_button"),
                    NavigationTabItem("Profil", Icons.Filled.Person, Icons.Outlined.Person, "tab_profil_button")
                )

                navigationTabs.forEach { item ->
                    val isSelected = activeTab == item.label
                    
                    val scale by animateFloatAsState(
                        targetValue = if (isSelected) 1.15f else 1.0f,
                        animationSpec = tween(200),
                        label = "tab_scale"
                    )

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clickable { activeTab = item.label }
                            .testTag(item.testTag),
                        contentAlignment = Alignment.Center
                    ) {
                        if (isSelected) {
                            // Active State High Contrast Gradient bubble glow
                            Box(
                                modifier = Modifier
                                    .size(width = 54.dp, height = 44.dp)
                                    .scale(scale)
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(
                                        brush = Brush.horizontalGradient(
                                            colors = listOf(
                                                MaterialTheme.colorScheme.primary,
                                                MaterialTheme.colorScheme.primary.copy(alpha = 0.8f)
                                            )
                                        )
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = item.activeIcon,
                                    contentDescription = item.label,
                                    tint = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        } else {
                            // Inactive State Outlined Icons
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = item.inactiveIcon,
                                    contentDescription = item.label,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                                    modifier = Modifier.size(22.dp)
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = item.label,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

data class NavigationTabItem(
    val label: String,
    val activeIcon: ImageVector,
    val inactiveIcon: ImageVector,
    val testTag: String
)
