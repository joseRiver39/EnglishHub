package com.englishhub.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishhub.data.local.entity.Vocabulary
import com.englishhub.repository.VocabularyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class VocabularyViewModel @Inject constructor(
    private val vocabularyRepository: VocabularyRepository
) : ViewModel() {

    private val _vocabularyList = MutableStateFlow<List<Vocabulary>>(emptyList())
    val vocabularyList: StateFlow<List<Vocabulary>> = _vocabularyList

    fun loadAllVocabulary() {
        viewModelScope.launch {
            vocabularyRepository.getAllVocabulary().collect { list ->
                _vocabularyList.value = list
            }
        }
    }

    fun markAsLearned(id: String, learned: Boolean) {
        viewModelScope.launch {
            vocabularyRepository.markAsLearned(id, learned)
        }
    }
}
