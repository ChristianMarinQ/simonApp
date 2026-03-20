package com.example.simonapp.features.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.simonapp.R
import com.example.simonapp.core.theme.*

@Composable
fun HomeScreen(
    onStartGame: (String) -> Unit,
    viewModel: HomeViewModel = viewModel()
) {
    val playerName by viewModel.playerName.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        // Logo: 4 squares
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(modifier = Modifier.size(80.dp).background(BlueGameNormal))
                Box(modifier = Modifier.size(80.dp).background(GreenGameNormal))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(modifier = Modifier.size(80.dp).background(YellowGameNormal))
                Box(modifier = Modifier.size(80.dp).background(RedGameNormal))
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Title
        Text(
            text = stringResource(id = R.string.app_name),
            style = MaterialTheme.typography.displayMedium.copy(
                fontWeight = FontWeight.Black,
                letterSpacing = (-1).sp,
                color = Color.Black
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Description
        Text(
            text = stringResource(id = R.string.home_description),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Medium,
                lineHeight = 22.sp
            ),
            color = Color.Black
        )

        // Spacer to balance vertical position
        Spacer(modifier = Modifier.weight(1f))

        // Name Input Section
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = stringResource(id = R.string.player_name_label),
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Black,
                    color = Color.Black
                )
            )
            Spacer(modifier = Modifier.height(8.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(3.dp, Color.Black)
                    .padding(16.dp)
            ) {
                if (playerName.isEmpty()) {
                    Text(
                        text = stringResource(id = R.string.player_name_placeholder),
                        color = Color.LightGray,
                        style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    )
                }
                BasicTextField(
                    value = playerName,
                    onValueChange = { viewModel.onNameChange(it) },
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = TextStyle(
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color.Black
                    ),
                    singleLine = true
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Start Button
        Button(
            onClick = { if (playerName.isNotBlank()) onStartGame(playerName) },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            shape = RectangleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF0055FF),
                disabledContainerColor = Color(0xFF0055FF).copy(alpha = 0.5f)
            ),
            enabled = playerName.isNotBlank()
        ) {
            Text(
                text = stringResource(id = R.string.start_game_button),
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Black,
                    color = Color.White
                )
            )
        }

        // Added weight at the bottom to push the input section more towards the center
        Spacer(modifier = Modifier.weight(1.2f))
    }
}
