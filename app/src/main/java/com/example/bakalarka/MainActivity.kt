package com.example.bakalarka

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import com.example.bakalarka.ui.theme.screens.MainMenuScreen
import com.example.bakalarka.ui.theme.screens.GameScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            var currentScreen by remember {
                mutableStateOf("menu")
            }

            val context = LocalContext.current

            when (currentScreen) {

                "menu" -> MainMenuScreen(
                    onStartGame = {
                        currentScreen = "game"
                    },
                    onExitGame = {
                        finish()
                    }
                )

                "game" -> GameScreen()
            }
        }
    }
}