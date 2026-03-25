package com.thonght.aichatbotandroid.data.repository

import com.thonght.aichatbotandroid.domain.model.ChatPreview
import com.thonght.aichatbotandroid.domain.repository.ChatRepository

class ChatRepositoryImpl : ChatRepository {
    override fun getPreview(): ChatPreview {
        return ChatPreview(
            title = "AI Chatbot Android",
            description = "Public demo project showing Kotlin, Compose, MVVM, and clean architecture structure."
        )
    }
}
