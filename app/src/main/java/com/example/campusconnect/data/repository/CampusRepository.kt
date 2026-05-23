package com.example.campusconnect.data.repository

import com.example.campusconnect.domain.model.CampusSnapshot
import kotlinx.coroutines.flow.Flow

interface CampusRepository {
    val snapshot: Flow<CampusSnapshot>
    suspend fun createPost(content: String, category: String, anonymous: Boolean)
    suspend fun createComplaint(title: String, category: String, priority: String, anonymous: Boolean)
    suspend fun createListing(title: String, price: Int, category: String)
    suspend fun createLostFound(title: String, type: String, location: String)
    suspend fun uploadNote(title: String, subject: String)
    suspend fun registerEvent(eventId: String)
    suspend fun toggleClubJoin(clubId: String)
    suspend fun sendMessage(chatId: String, text: String)
    suspend fun askAssistant(question: String): String
    suspend fun markNotificationRead(id: String)
}
