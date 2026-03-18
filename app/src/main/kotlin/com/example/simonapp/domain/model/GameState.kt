package com.example.simonapp.domain.model

data class GameState(
    val sequence: List<ColorOption> = emptyList(),
    val userSequence: List<ColorOption> = emptyList(),
    val currentRound: Int = 1,
    val isPlayingSequence: Boolean = false,
    val highlightedColor: ColorOption? = null,
    val isGameOver: Boolean = false,
    val score: Int = 0
)
