package com.example.prueba1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.prueba1.ui.screens.ControlDeObraLoginScreen
import com.example.prueba1.ui.screens.ControlDeObraMainScreen
import com.example.prueba1.ui.screens.ControlDeObraSplashScreen
import com.example.prueba1.ui.theme.Prueba1Theme
import kotlinx.coroutines.delay

private enum class AuthStage {
    Splash,
    Login,
    Authenticated
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var darkTheme by rememberSaveable { mutableStateOf(true) }

            Prueba1Theme(darkTheme = darkTheme) {
                ControlDeObraApp(
                    darkTheme = darkTheme,
                    onDarkThemeChange = { darkTheme = it }
                )
            }
        }
    }
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
private fun ControlDeObraApp(
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit
) {
    var stage by rememberSaveable { mutableStateOf(AuthStage.Splash) }
    var loginLoading by rememberSaveable { mutableStateOf(false) }
    var loginError by rememberSaveable { mutableStateOf<String?>(null) }

    LaunchedEffect(stage, loginLoading) {
        if (stage == AuthStage.Splash) {
            delay(1300)
            stage = AuthStage.Login
        }
        if (loginLoading) {
            delay(900)
            loginLoading = false
            stage = AuthStage.Authenticated
        }
    }

    AnimatedContent(
        targetState = stage,
        transitionSpec = {
            (fadeIn() + slideInHorizontally { it / 6 }) togetherWith
                (fadeOut() + slideOutHorizontally { -it / 8 })
        },
        label = "Transicion principal"
    ) { currentStage ->
        when (currentStage) {
            AuthStage.Splash -> ControlDeObraSplashScreen()
            AuthStage.Login -> ControlDeObraLoginScreen(
                isLoading = loginLoading,
                errorMessage = loginError,
                onLoginClick = { user, password ->
                    if (user == "supervisor.demo" && password == "Obra2026") {
                        loginError = null
                        loginLoading = true
                    } else {
                        loginError = "Credenciales incorrectas. Verifica el usuario y la contraseña."
                    }
                }
            )

            AuthStage.Authenticated -> ControlDeObraMainScreen(
                darkTheme = darkTheme,
                onDarkThemeChange = onDarkThemeChange,
                onLogout = {
                    stage = AuthStage.Login
                    loginError = null
                    loginLoading = false
                }
            )
        }
    }
}
