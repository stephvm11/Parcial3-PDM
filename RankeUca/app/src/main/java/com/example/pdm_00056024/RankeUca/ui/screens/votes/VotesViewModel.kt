package com.example.pdm_00056024.RankeUca.ui.screens.votes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.pdm_00056024.RankeUca.data.repositories.repositoryVote.VoteRepository
import com.example.pdm_00097524.RankeUca.RankeUcaApplication
import com.example.pdm_00097524.RankeUca.data.model.Question
import com.example.pdm_00097524.RankeUca.data.repositories.repositoryOfflineFirst.QuestionOfflineFirstRepository
import com.example.pdm_00097524.RankeUca.data.repositories.repositoryRoom.QuestionRepository
import com.example.pdm_00097524.RankeUca.ui.screens.questions.QuestionViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class VotesViewModel (
    private val questionReRepository: QuestionOfflineFirstRepository
): ViewModel(){
    val questions: StateFlow<List<Question>> =
        questionReRepository.getQuestions()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )
    private val _isLoading = MutableStateFlow<Boolean>(false)
    val loading = _isLoading.asStateFlow()
    private val _refreshing = MutableStateFlow<Boolean>(false)

    val refreshing = _refreshing.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)

    val error = _error.asStateFlow()

    init {
        refreshQuestions()
    }

    fun refreshQuestions(){
        viewModelScope.launch {
            _error.value = null
            _refreshing.value = true

            questionReRepository.refreshMasivo()
                .onSuccess {

                }
                .onFailure { error ->
                    _error.value = "Error al cargar las preguntas: ${error}"
                }

            _refreshing.value = false

        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as RankeUcaApplication
                VotesViewModel(app.appProvider.provideQuestionOfflineFirstRepository())
            }
        }
    }
}