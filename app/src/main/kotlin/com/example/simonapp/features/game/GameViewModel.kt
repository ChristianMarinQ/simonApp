package com.example.simonapp.features.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.simonapp.domain.model.ColorOption
import com.example.simonapp.domain.model.GameState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

class GameViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(GameState())
    val uiState: StateFlow<GameState> = _uiState.asStateFlow()

    private val MAX_SEQUENCE = 10

    init {
        startGame()
    }

    private fun startGame() {
        val firstColor = ColorOption.entries[Random.nextInt(ColorOption.entries.size)]
        _uiState.update { it.copy(sequence = listOf(firstColor)) }
        playSequence()
    }

    private fun playSequence() {
        viewModelScope.launch {
            _uiState.update { it.copy(isPlayingSequence = true, userSequence = emptyList()) }
            delay(1000)
            for (color in _uiState.value.sequence) {
                _uiState.update { it.copy(highlightedColor = color) }
                delay(1200) // Increased highlight duration from 800ms to 1200ms
                _uiState.update { it.copy(highlightedColor = null) }
                delay(300) // Slightly increased pause between colors
            }
            _uiState.update { it.copy(isPlayingSequence = false) }
        }
    }

    fun onColorClick(color: ColorOption) {
        val currentState = _uiState.value
        if (currentState.isPlayingSequence || currentState.isGameOver) return

        val currentUserSequence = currentState.userSequence + color
        val index = currentUserSequence.size - 1

        if (color == currentState.sequence[index]) {
            if (currentUserSequence.size == currentState.sequence.size) {
                val newScore = currentUserSequence.size
                _uiState.update { it.copy(userSequence = currentUserSequence, score = newScore) }
                
                if (newScore >= MAX_SEQUENCE) {
                    _uiState.update { it.copy(isGameOver = true) }
                } else {
                    nextRound()
                }
            } else {
                _uiState.update { it.copy(userSequence = currentUserSequence) }
            }
        } else {
            _uiState.update { it.copy(isGameOver = true) }
        }
    }

    private fun nextRound() {
        val nextColor = ColorOption.entries[Random.nextInt(ColorOption.entries.size)]
        _uiState.update { 
            it.copy(
                sequence = it.sequence + nextColor,
                currentRound = it.currentRound + 1
            ) 
        }
        playSequence()
    }
}
