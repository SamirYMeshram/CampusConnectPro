package com.example.campusconnect.di

import com.example.campusconnect.data.repository.CampusRepository
import com.example.campusconnect.data.repository.DemoCampusRepository

object AppContainer {
    val repository: CampusRepository by lazy { DemoCampusRepository() }
}
