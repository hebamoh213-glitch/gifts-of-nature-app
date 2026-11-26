package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.core.AppProgressState
import com.example.core.ProgressRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(
    private val repository: ProgressRepository
) : ViewModel() {

    val progressState: StateFlow<AppProgressState> = repository.progressFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AppProgressState()
    )

    // Strictly Lesson 1 actions
    fun markLesson1SectionComplete(sectionId: String) {
        viewModelScope.launch {
            repository.markLesson1SectionComplete(sectionId)
        }
    }

    fun saveLesson1FinalTest(total: Int, correct: Int) {
        viewModelScope.launch {
            repository.saveLesson1FinalTest(total, correct)
        }
    }

    fun resetLesson1Progress() {
        viewModelScope.launch {
            repository.resetLesson1Progress()
        }
    }

    // Strictly Lesson 2 actions
    fun markLesson2SectionComplete(sectionId: String) {
        viewModelScope.launch {
            repository.markLesson2SectionComplete(sectionId)
        }
    }

    fun saveLesson2FinalTest(total: Int, correct: Int) {
        viewModelScope.launch {
            repository.saveLesson2FinalTest(total, correct)
        }
    }

    fun saveLesson2WritingDraft(text: String) {
        viewModelScope.launch {
            repository.saveLesson2WritingDraft(text)
        }
    }

    fun resetLesson2Progress() {
        viewModelScope.launch {
            repository.resetLesson2Progress()
        }
    }

    class Factory(private val repository: ProgressRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return MainViewModel(repository) as T
        }
    }
}
