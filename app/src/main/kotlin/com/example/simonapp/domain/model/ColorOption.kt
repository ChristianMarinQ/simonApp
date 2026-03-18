package com.example.simonapp.domain.model

import androidx.compose.ui.graphics.Color
import com.example.simonapp.core.theme.*

enum class ColorOption(val normalColor: Color, val darkColor: Color) {
    ROJO(RedGame, RedGameDark),
    VERDE(GreenGame, GreenGameDark),
    AZUL(BlueGame, BlueGameDark),
    AMARILLO(YellowGame, YellowGameDark)
}
