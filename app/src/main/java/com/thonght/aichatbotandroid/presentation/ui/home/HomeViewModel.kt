package com.thonght.aichatbotandroid.presentation.ui.home

import androidx.lifecycle.ViewModel
import com.thonght.aichatbotandroid.data.repository.ChatRepositoryImpl
import com.thonght.aichatbotandroid.domain.usecase.GetChatPreviewUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel : ViewModel() {
    private val getChatPreviewUseCase = GetChatPreviewUseCase(ChatRepositoryImpl())

    private val _uiState = MutableStateFlow(
        getChatPreviewUseCase().let { preview ->
            HomeUiState(
                title = preview.title,
                description = preview.description
            )
        }
    )
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
}
