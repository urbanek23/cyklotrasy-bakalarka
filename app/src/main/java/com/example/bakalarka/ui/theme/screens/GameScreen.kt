package com.example.bakalarka.ui.theme.screens

import androidx.compose.runtime.*

@Composable
fun GameScreen() {

    var currentPhase by remember {
        mutableIntStateOf(2)
    }

    when (currentPhase) {

        1 -> {
            Level1Phase1Screen(
                onPhaseCompleted = {
                    currentPhase = 2
                }
            )
        }

        2 -> {
            Level1Phase2Screen()
        }
    }
}
