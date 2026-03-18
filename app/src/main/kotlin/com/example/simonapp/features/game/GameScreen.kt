package com.example.simonapp.features.game

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.simonapp.domain.model.ColorOption

@Composable
fun GameScreen(
    playerName: String,
    onGameOver: (String, Int) -> Unit,
    viewModel: GameViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isGameOver) {
        if (uiState.isGameOver) {
            onGameOver(playerName, uiState.score)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Jugador: $playerName",
            style = MaterialTheme.typography.headlineSmall
        )
        Text(
            text = "Ronda: ${uiState.currentRound}",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        // 2x2 Grid of buttons
        Column {
            Row {
                ColorButton(
                    colorOption = ColorOption.VERDE,
                    isHighlighted = uiState.highlightedColor == ColorOption.VERDE,
                    onClick = { viewModel.onColorClick(ColorOption.VERDE) }
                )
                ColorButton(
                    colorOption = ColorOption.ROJO,
                    isHighlighted = uiState.highlightedColor == ColorOption.ROJO,
                    onClick = { viewModel.onColorClick(ColorOption.ROJO) }
                )
            }
            Row {
                ColorButton(
                    colorOption = ColorOption.AMARILLO,
                    isHighlighted = uiState.highlightedColor == ColorOption.AMARILLO,
                    onClick = { viewModel.onColorClick(ColorOption.AMARILLO) }
                )
                ColorButton(
                    colorOption = ColorOption.AZUL,
                    isHighlighted = uiState.highlightedColor == ColorOption.AZUL,
                    onClick = { viewModel.onColorClick(ColorOption.AZUL) }
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        if (uiState.isPlayingSequence) {
            Text("Observa la secuencia...", style = MaterialTheme.typography.bodyLarge)
        } else {
            Text("¡Tu turno!", style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
fun ColorButton(
    colorOption: ColorOption,
    isHighlighted: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(150.dp)
            .padding(8.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(if (isHighlighted) colorOption.normalColor else colorOption.darkColor)
            .clickable { onClick() }
    )
}
