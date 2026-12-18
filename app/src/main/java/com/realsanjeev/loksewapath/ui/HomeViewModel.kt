package com.realsanjeev.loksewapath.ui

import androidx.lifecycle.ViewModel
import com.realsanjeev.loksewapath.data.DemoContent
import com.realsanjeev.loksewapath.data.HomeUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(DemoContent.home)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
}
