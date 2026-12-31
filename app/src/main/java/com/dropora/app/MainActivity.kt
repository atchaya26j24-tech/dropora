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
import com.dropora.app.ui.DroporaApp
import com.dropora.app.ui.LoginScreen
import com.dropora.app.ui.ProfileScreen
import com.dropora.app.ui.SignInScreen
import com.dropora.app.ui.SplashScreen
import com.dropora.app.ui.UserProfile
import com.dropora.app.ui.WelcomeScreen
import com.dropora.app.ui.theme.DroporaTheme

private enum class AppScreen {
    SPLASH,
    WELCOME,
    LOGIN,
    SIGN_IN,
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
                                currentScreen = AppScreen.HOME
                            },
                            onGoToSignIn = { currentScreen = AppScreen.SIGN_IN },
                            onBack = { currentScreen = AppScreen.WELCOME }
                        )
                        AppScreen.SIGN_IN -> SignInScreen(
                            onSignInSuccess = { role ->
                                userProfile = userProfile.copy(role = role)
                                currentScreen = AppScreen.HOME
                            },
                            onGoToLogin = { currentScreen = AppScreen.LOGIN }
                        )
                        AppScreen.HOME -> DroporaApp(
                            onOpenProfile = { currentScreen = AppScreen.PROFILE }
                        )
                        AppScreen.PROFILE -> ProfileScreen(
                            profile = userProfile,
                            onUpdateProfile = { userProfile = it },
                            onBack = { currentScreen = AppScreen.HOME },
                            onLogout = { currentScreen = AppScreen.LOGIN }
                        )
                    }
                }
            }
        }
    }
}
