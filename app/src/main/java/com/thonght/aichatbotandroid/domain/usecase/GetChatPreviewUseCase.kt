package com.thonght.aichatbotandroid.domain.usecase

import com.thonght.aichatbotandroid.domain.model.ChatPreview
import com.thonght.aichatbotandroid.domain.repository.ChatRepository

class GetChatPreviewUseCase(
    private val repository: ChatRepository
) {
    operator fun invoke(): ChatPreview = repository.getPreview()
}
