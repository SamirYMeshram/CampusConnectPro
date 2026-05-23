package com.example.campusconnect.data.mapper

import com.example.campusconnect.data.remote.dto.UserDto
import com.example.campusconnect.domain.model.CampusUser
import com.example.campusconnect.domain.model.UserRole

fun UserDto.toDomain(): CampusUser = CampusUser(
    uid = uid,
    name = name.ifBlank { "Campus User" },
    email = email,
    phone = "",
    department = department.ifBlank { "Unknown" },
    semester = semester,
    rollNumber = "",
    role = runCatching { UserRole.valueOf(role) }.getOrDefault(UserRole.Student),
    bio = "",
    skills = emptyList(),
    interests = emptyList(),
    verified = verified,
    blocked = blocked,
    reputationPoints = reputationPoints,
    badges = emptyList(),
    online = false
)
