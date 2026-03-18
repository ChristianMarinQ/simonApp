package com.example.simonapp.features.results

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ResultsViewModel : ViewModel() {
    private val _playerName = MutableStateFlow("")
    val playerName: StateFlow<String> = _playerName

    private val _score = MutableStateFlow(0)
    val score: StateFlow<Int> = _score

    fun setResults(name: String, finalScore: Int) {
        _playerName.value = name
        _score.value = finalScore
    }
}
