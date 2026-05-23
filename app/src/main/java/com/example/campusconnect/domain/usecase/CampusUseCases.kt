package com.example.campusconnect.domain.usecase

import com.example.campusconnect.data.repository.CampusRepository

class CreatePostUseCase(private val repository: CampusRepository) {
    suspend operator fun invoke(content: String, category: String, anonymous: Boolean) = repository.createPost(content, category, anonymous)
}

class SubmitComplaintUseCase(private val repository: CampusRepository) {
    suspend operator fun invoke(title: String, category: String, priority: String, anonymous: Boolean) = repository.createComplaint(title, category, priority, anonymous)
}

class AskCampusAssistantUseCase(private val repository: CampusRepository) {
    suspend operator fun invoke(question: String) = repository.askAssistant(question)
}
