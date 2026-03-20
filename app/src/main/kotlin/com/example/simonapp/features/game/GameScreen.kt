package com.example.simonapp.features.game

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.simonapp.R
import com.example.simonapp.core.theme.*
import com.example.simonapp.domain.model.ColorOption

@Composable
fun GameScreen(
    playerName: String,
    onGameOver: (String, Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: GameViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isGameOver) {
        if (uiState.isGameOver) {
            onGameOver(playerName, uiState.score)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header Row: Player and Round
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            InfoCard(
                label = stringResource(id = R.string.game_player_label),
                value = playerName.uppercase(),
                modifier = Modifier.weight(1f)
            )
            InfoCard(
                label = stringResource(id = R.string.game_round_label),
                value = uiState.currentRound.toString().padStart(2, '0'),
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // Game Board
        Box(
            modifier = Modifier
                .aspectRatio(1f)
                .shadow(elevation = 8.dp, shape = RoundedCornerShape(32.dp))
                .clip(RoundedCornerShape(32.dp))
                .background(BackgroundGray)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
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
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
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
        }

        Spacer(modifier = Modifier.weight(1f))

        // Bottom Message
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(bottom = 32.dp)
        ) {
            val statusText = if (uiState.isPlayingSequence) {
                stringResource(id = R.string.game_status_observing)
            } else {
                stringResource(id = R.string.game_status_turn)
            }
            
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(modifier = Modifier.height(2.dp).weight(1f).background(BorderBlack))
                Text(
                    text = statusText,
                    modifier = Modifier.padding(horizontal = 16.dp),
                    style = MaterialTheme.typography.displaySmall.copy(
                        fontWeight = FontWeight.Black,
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                        fontSize = 36.sp,
                        color = TextDarkBlue
                    )
                )
                Box(modifier = Modifier.height(2.dp).weight(1f).background(BorderBlack))
            }
        }
    }
}

@Composable
fun InfoCard(label: String, value: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .shadow(elevation = 4.dp, shape = RoundedCornerShape(12.dp))
            .background(White, shape = RoundedCornerShape(12.dp))
            .border(2.dp, BorderBlack, shape = RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {
        Column {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = Color.Gray,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Black,
                color = TextDarkBlue
            )
        }
    }
}

@Composable
fun ColorButton(
    colorOption: ColorOption,
    isHighlighted: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    
    val shouldHighlight = isHighlighted || isPressed
    
    val animatedColor by animateColorAsState(
        targetValue = if (shouldHighlight) colorOption.highlightedColor else colorOption.normalColor,
        animationSpec = tween(durationMillis = if (shouldHighlight) 50 else 200),
        label = "colorAnimation"
    )

    Box(
        modifier = modifier
            .size(140.dp)
            .shadow(elevation = 4.dp, shape = RoundedCornerShape(24.dp))
            .clip(RoundedCornerShape(24.dp))
            .background(animatedColor)
            .border(2.dp, BorderBlack, shape = RoundedCornerShape(24.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
    )
}
