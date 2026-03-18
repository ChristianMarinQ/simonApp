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

    init {
        startGame()
    }

    private fun startGame() {
        val firstColor = ColorOption.values()[Random.nextInt(ColorOption.values().size)]
        _uiState.update { it.copy(sequence = listOf(firstColor)) }
        playSequence()
    }

    private fun playSequence() {
        viewModelScope.launch {
            _uiState.update { it.copy(isPlayingSequence = true, userSequence = emptyList()) }
            delay(1000)
            for (color in _uiState.value.sequence) {
                _uiState.update { it.copy(highlightedColor = color) }
                delay(800)
                _uiState.update { it.copy(highlightedColor = null) }
                delay(200)
            }
            _uiState.update { it.copy(isPlayingSequence = false) }
        }
    }

    fun onColorClick(color: ColorOption) {
        if (_uiState.value.isPlayingSequence || _uiState.value.isGameOver) return

        val currentUserSequence = _uiState.value.userSequence + color
        val index = currentUserSequence.size - 1

        if (color == _uiState.value.sequence[index]) {
            _uiState.update { it.copy(userSequence = currentUserSequence) }
            
            if (currentUserSequence.size == _uiState.value.sequence.size) {
                // Round completed
                _uiState.update { it.copy(score = it.sequence.size) }
                nextRound()
            }
        } else {
            // Game Over
            _uiState.update { it.copy(isGameOver = true) }
        }
    }

    private fun nextRound() {
        val nextColor = ColorOption.values()[Random.nextInt(ColorOption.values().size)]
        _uiState.update { 
            it.copy(
                sequence = it.sequence + nextColor,
                currentRound = it.currentRound + 1
            ) 
        }
        playSequence()
    }
}
