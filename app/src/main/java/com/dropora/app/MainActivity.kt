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
import com.dropora.app.ui.SplashScreen
import com.dropora.app.ui.theme.DroporaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DroporaTheme {
                var showSplash by remember { mutableStateOf(true) }

                Crossfade(
                    targetState = showSplash,
                    animationSpec = tween(durationMillis = 450),
                    label = "splashToHome"
                ) { isSplashVisible ->
                    if (isSplashVisible) {
                        SplashScreen(onFinished = { showSplash = false })
                    } else {
                        DroporaApp()
                    }
                }
            }
        }
    }
}
