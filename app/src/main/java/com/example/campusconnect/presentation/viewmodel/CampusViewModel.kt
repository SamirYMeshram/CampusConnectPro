package com.example.campusconnect.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.campusconnect.data.repository.CampusRepository
import com.example.campusconnect.domain.model.CampusSnapshot
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

sealed interface CampusScreenState {
    data object Loading : CampusScreenState
    data class Ready(val snapshot: CampusSnapshot) : CampusScreenState
    data class Error(val message: String) : CampusScreenState
}

class CampusViewModel(private val repository: CampusRepository) : ViewModel() {
    private val _uiState = MutableStateFlow<CampusScreenState>(CampusScreenState.Loading)
    val uiState: StateFlow<CampusScreenState> = _uiState.asStateFlow()

    private val _events = Channel<String>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    init {
        viewModelScope.launch {
            repository.snapshot.collect { snapshot ->
                _uiState.value = CampusScreenState.Ready(snapshot)
            }
        }
    }

    fun createPost(content: String, category: String, anonymous: Boolean) = runAction("Post created") {
        repository.createPost(content, category, anonymous)
    }

    fun createComplaint(title: String, category: String, priority: String, anonymous: Boolean) = runAction("Complaint submitted") {
        repository.createComplaint(title, category, priority, anonymous)
    }

    fun createListing(title: String, price: Int, category: String) = runAction("Marketplace listing added") {
        repository.createListing(title, price, category)
    }

    fun createLostFound(title: String, type: String, location: String) = runAction("Lost/Found item published") {
        repository.createLostFound(title, type, location)
    }

    fun uploadNote(title: String, subject: String) = runAction("Notes uploaded for approval") {
        repository.uploadNote(title, subject)
    }

    fun registerEvent(eventId: String) = runAction("Event registered. QR pass generated") {
        repository.registerEvent(eventId)
    }

    fun toggleClubJoin(clubId: String) = runAction("Club membership updated") {
        repository.toggleClubJoin(clubId)
    }

    fun sendMessage(chatId: String, text: String) = runAction("Message sent") {
        repository.sendMessage(chatId, text)
    }

    fun markNotificationRead(id: String) = runAction("Notification marked read") {
        repository.markNotificationRead(id)
    }

    fun askAssistant(question: String, onAnswer: (String) -> Unit) {
        viewModelScope.launch {
            try {
                val answer = repository.askAssistant(question)
                onAnswer(answer)
            } catch (t: Throwable) {
                _events.send(t.message ?: "Assistant failed")
            }
        }
    }

    private fun runAction(success: String, block: suspend () -> Unit) {
        viewModelScope.launch {
            try {
                block()
                _events.send(success)
            } catch (t: Throwable) {
                _events.send(t.message ?: "Something went wrong")
            }
        }
    }
}

class CampusViewModelFactory(private val repository: CampusRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return CampusViewModel(repository) as T
    }
}
