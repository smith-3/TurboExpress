package com.stellaridea.turboexpress

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AppViewModel: ViewModel() {
    private  val _appState = MutableStateFlow(AppState())
    val appState : StateFlow<AppState> = _appState.asStateFlow()
}