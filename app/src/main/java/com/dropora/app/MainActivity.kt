package com.dropora.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.dropora.app.model.UserRole
import com.dropora.app.ui.AdminDashboardScreen
import com.dropora.app.ui.DeliveryHistoryScreen
import com.dropora.app.ui.DeliveryRouteSheetScreen
import com.dropora.app.ui.DroporaApp
import com.dropora.app.ui.LiveTrackingScreen
import com.dropora.app.ui.LoginScreen
import com.dropora.app.ui.MapLocationScreen
import com.dropora.app.ui.MaterialAllocationScreen
import com.dropora.app.ui.ProfileScreen
import com.dropora.app.ui.ReliefManagementScreen
import com.dropora.app.ui.ReliefRequestScreen
import com.dropora.app.ui.ResourceManagementScreen
import com.dropora.app.ui.RoutePlannerScreen
import com.dropora.app.ui.SafetyGuidesScreen
import com.dropora.app.ui.SignInScreen
import com.dropora.app.ui.SplashScreen
import com.dropora.app.ui.UserProfile
import com.dropora.app.ui.VolunteerDashboardScreen
import com.dropora.app.ui.VolunteerManagementScreen
import com.dropora.app.ui.WelcomeScreen
import com.dropora.app.ui.theme.DroporaTheme

private enum class AppScreen {
    SPLASH,
    WELCOME,
    LOGIN,
    SIGN_IN,
    ADMIN_DASHBOARD,
    VOLUNTEER_DASHBOARD,
    RELIEF_REQUEST,
    RELIEF_MANAGEMENT,
    RESOURCE_MANAGEMENT,
    VOLUNTEER_MANAGEMENT,
    MATERIAL_ALLOCATION,
    MAP_LOCATION,
    ROUTE_PLANNER,
    ROUTE_SHEET,
    LIVE_TRACKING,
    SAFETY_GUIDES,
    DELIVERY_HISTORY,
    HOME,
    PROFILE
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DroporaTheme {
                var currentScreen by remember { mutableStateOf(AppScreen.SPLASH) }
                var userProfile by remember { mutableStateOf(UserProfile()) }

                Crossfade(
                    targetState = currentScreen,
                    animationSpec = tween(durationMillis = 450),
                    label = "screenTransition"
                ) { screen ->
                    when (screen) {
                        AppScreen.SPLASH -> SplashScreen(
                            onFinished = { currentScreen = AppScreen.WELCOME }
                        )
                        AppScreen.WELCOME -> WelcomeScreen(
                            onGetStarted = { currentScreen = AppScreen.LOGIN }
                        )
                        AppScreen.LOGIN -> LoginScreen(
                            onLoginSuccess = { role ->
                                userProfile = userProfile.copy(role = role)
                                currentScreen = if (role == UserRole.ADMIN) {
                                    AppScreen.ADMIN_DASHBOARD
                                } else {
                                    AppScreen.VOLUNTEER_DASHBOARD
                                }
                            },
                            onGoToSignIn = { currentScreen = AppScreen.SIGN_IN },
                            onBack = { currentScreen = AppScreen.WELCOME }
                        )
                        AppScreen.SIGN_IN -> SignInScreen(
                            onSignInSuccess = { role ->
                                userProfile = userProfile.copy(role = role)
                                currentScreen = if (role == UserRole.ADMIN) {
                                    AppScreen.ADMIN_DASHBOARD
                                } else {
                                    AppScreen.VOLUNTEER_DASHBOARD
                                }
                            },
                            onGoToLogin = { currentScreen = AppScreen.LOGIN }
                        )
                        AppScreen.ADMIN_DASHBOARD -> AdminDashboardScreen(
                            onOpenDrops = { currentScreen = AppScreen.HOME },
                            onOpenReliefRequest = { currentScreen = AppScreen.RELIEF_REQUEST },
                            onOpenReliefManagement = { currentScreen = AppScreen.RELIEF_MANAGEMENT },
                            onOpenResourceManagement = { currentScreen = AppScreen.RESOURCE_MANAGEMENT },
                            onOpenVolunteerManagement = { currentScreen = AppScreen.VOLUNTEER_MANAGEMENT },
                            onOpenMaterialAllocation = { currentScreen = AppScreen.MATERIAL_ALLOCATION },
                            onOpenMaps = { currentScreen = AppScreen.MAP_LOCATION },
                            onOpenRoutePlanner = { currentScreen = AppScreen.ROUTE_PLANNER },
                            onOpenRouteSheet = { currentScreen = AppScreen.ROUTE_SHEET },
                            onOpenLiveTracking = { currentScreen = AppScreen.LIVE_TRACKING },
                            onOpenSafetyGuides = { currentScreen = AppScreen.SAFETY_GUIDES },
                            onOpenDeliveryHistory = { currentScreen = AppScreen.DELIVERY_HISTORY },
                            onOpenProfile = { currentScreen = AppScreen.PROFILE }
                        )
                        AppScreen.DELIVERY_HISTORY -> DeliveryHistoryScreen(
                            onBack = { currentScreen = AppScreen.ADMIN_DASHBOARD }
                        )
                        AppScreen.SAFETY_GUIDES -> SafetyGuidesScreen(
                            onBack = {
                                currentScreen = if (userProfile.role == UserRole.ADMIN) {
                                    AppScreen.ADMIN_DASHBOARD
                                } else {
                                    AppScreen.VOLUNTEER_DASHBOARD
                                }
                            }
                        )
                        AppScreen.LIVE_TRACKING -> LiveTrackingScreen(
                            onBack = { currentScreen = AppScreen.ADMIN_DASHBOARD }
                        )
                        AppScreen.ROUTE_SHEET -> DeliveryRouteSheetScreen(
                            onBack = { currentScreen = AppScreen.ADMIN_DASHBOARD }
                        )
                        AppScreen.ROUTE_PLANNER -> RoutePlannerScreen(
                            onBack = { currentScreen = AppScreen.ADMIN_DASHBOARD }
                        )
                        AppScreen.MAP_LOCATION -> MapLocationScreen(
                            onBack = { currentScreen = AppScreen.ADMIN_DASHBOARD }
                        )
                        AppScreen.MATERIAL_ALLOCATION -> MaterialAllocationScreen(
                            onBack = { currentScreen = AppScreen.ADMIN_DASHBOARD }
                        )
                        AppScreen.VOLUNTEER_MANAGEMENT -> VolunteerManagementScreen(
                            onBack = { currentScreen = AppScreen.ADMIN_DASHBOARD }
                        )
                        AppScreen.RESOURCE_MANAGEMENT -> ResourceManagementScreen(
                            onBack = { currentScreen = AppScreen.ADMIN_DASHBOARD }
                        )
                        AppScreen.RELIEF_MANAGEMENT -> ReliefManagementScreen(
                            onBack = { currentScreen = AppScreen.ADMIN_DASHBOARD }
                        )
                        AppScreen.VOLUNTEER_DASHBOARD -> VolunteerDashboardScreen(
                            onOpenDrops = { currentScreen = AppScreen.HOME },
                            onOpenReliefRequest = { currentScreen = AppScreen.RELIEF_REQUEST },
                            onOpenSafetyGuides = { currentScreen = AppScreen.SAFETY_GUIDES },
                            onOpenProfile = { currentScreen = AppScreen.PROFILE }
                        )
                        AppScreen.RELIEF_REQUEST -> ReliefRequestScreen(
                            onBack = {
                                currentScreen = if (userProfile.role == UserRole.ADMIN) {
                                    AppScreen.ADMIN_DASHBOARD
                                } else {
                                    AppScreen.VOLUNTEER_DASHBOARD
                                }
                            }
                        )
                        AppScreen.HOME -> DroporaApp(
                            onOpenProfile = { currentScreen = AppScreen.PROFILE }
                        )
                        AppScreen.PROFILE -> ProfileScreen(
                            profile = userProfile,
                            onUpdateProfile = { userProfile = it },
                            onBack = {
                                currentScreen = if (userProfile.role == UserRole.ADMIN) {
                                    AppScreen.ADMIN_DASHBOARD
                                } else {
                                    AppScreen.VOLUNTEER_DASHBOARD
                                }
                            },
                            onLogout = { currentScreen = AppScreen.LOGIN }
                        )
                    }
                }
            }
        }
    }
}
