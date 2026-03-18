package com.example.simonapp.features.home

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class HomeViewModel : ViewModel() {
    private val _playerName = MutableStateFlow("")
    val playerName: StateFlow<String> = _playerName

    fun onNameChange(newName: String) {
        _playerName.value = newName
    }
}
