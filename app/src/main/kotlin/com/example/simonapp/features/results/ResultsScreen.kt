package com.example.simonapp.features.results

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.simonapp.R
import com.example.simonapp.core.theme.*

@Composable
fun ResultsScreen(
    playerName: String,
    score: Int,
    onRestart: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isWinner = score >= 10

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(60.dp))

        // Title Section
        Text(
            text = if (isWinner) stringResource(id = R.string.results_title_win) 
                   else stringResource(id = R.string.results_title_game_over),
            style = MaterialTheme.typography.displaySmall.copy(
                fontWeight = FontWeight.Black,
                color = if (isWinner) TextDarkBlue else RedGame,
                letterSpacing = (-1).sp
            ),
            textAlign = TextAlign.Center
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = if (isWinner) stringResource(id = R.string.results_subtitle_win)
                   else stringResource(id = R.string.results_subtitle_game_over),
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Medium,
                color = Color.Gray.copy(alpha = 0.8f)
            ),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Score Card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(elevation = 8.dp, shape = RoundedCornerShape(24.dp))
                .background(BackgroundGray, shape = RoundedCornerShape(24.dp))
                .padding(vertical = 40.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = stringResource(id = R.string.results_score_label),
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray,
                        letterSpacing = 2.sp
                    )
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = "$score",
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontSize = 120.sp,
                        fontWeight = FontWeight.Black,
                        color = TextDarkBlue
                    )
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                // Blue line indicator
                Box(
                    modifier = Modifier
                        .width(60.dp)
                        .height(6.dp)
                        .background(BlueGameNormal, shape = RoundedCornerShape(3.dp))
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Restart Button
        Button(
            onClick = onRestart,
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0055FF))
        ) {
            Text(
                text = stringResource(id = R.string.results_restart_button),
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Black,
                    color = Color.White
                )
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
    }
}
