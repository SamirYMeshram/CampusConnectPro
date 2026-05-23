package com.example.campusconnect.data.remote.dto

/** Firebase DTOs stay nullable/defaulted because Firestore documents may be partially missing. */
data class UserDto(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val department: String = "",
    val semester: Int = 0,
    val role: String = "Student",
    val verified: Boolean = false,
    val blocked: Boolean = false,
    val reputationPoints: Int = 0,
    val createdAt: Long = 0L,
    val updatedAt: Long = 0L
)

data class PostDto(
    val postId: String = "",
    val authorId: String = "",
    val content: String = "",
    val category: String = "General",
    val visibility: String = "Campus",
    val likeCount: Int = 0,
    val commentCount: Int = 0,
    val pinned: Boolean = false,
    val anonymous: Boolean = false,
    val createdAt: Long = 0L
)

data class EventDto(
    val eventId: String = "",
    val title: String = "",
    val category: String = "Workshop",
    val venue: String = "",
    val capacity: Int = 0,
    val registrationCount: Int = 0,
    val approvalStatus: String = "Pending",
    val createdAt: Long = 0L
)

data class ComplaintDto(
    val complaintId: String = "",
    val userId: String = "",
    val title: String = "",
    val category: String = "Other",
    val status: String = "Submitted",
    val anonymous: Boolean = false,
    val priority: String = "Medium",
    val ticketNumber: String = "",
    val createdAt: Long = 0L
)
