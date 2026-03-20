package com.example.simonapp.domain.model

import androidx.compose.ui.graphics.Color
import com.example.simonapp.core.theme.*

enum class ColorOption(val normalColor: Color, val highlightedColor: Color) {
    ROJO(RedGameNormal, RedGame),
    VERDE(GreenGameNormal, GreenGame),
    AZUL(BlueGameNormal, BlueGame),
    AMARILLO(YellowGameNormal, YellowGame)
}
