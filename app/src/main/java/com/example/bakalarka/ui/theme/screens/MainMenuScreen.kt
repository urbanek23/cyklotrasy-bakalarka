package com.example.bakalarka.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MainMenuScreen(
    onStartGame: () -> Unit,
    onExitGame: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(
            onClick = onStartGame,
            modifier = Modifier.width(200.dp)
        ) {
            Text("Start Game")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onExitGame,
            modifier = Modifier.width(200.dp)
        ) {
            Text("Exit Game")
        }
    }
}