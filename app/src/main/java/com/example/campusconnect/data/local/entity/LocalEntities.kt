package com.example.campusconnect.data.local.entity

/** Room-ready local cache models. Add @Entity annotations when enabling KSP/Room compiler. */
data class CachedPostEntity(
    val postId: String,
    val payloadJson: String,
    val cachedAt: Long
)

data class CachedHomeEntity(
    val key: String,
    val payloadJson: String,
    val expiresAt: Long
)

data class UploadQueueEntity(
    val localId: String,
    val type: String,
    val filePath: String,
    val retryCount: Int,
    val createdAt: Long
)
