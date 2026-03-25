package com.thonght.aichatbotandroid.domain.repository

import com.thonght.aichatbotandroid.domain.model.ChatPreview

interface ChatRepository {
    fun getPreview(): ChatPreview
}
