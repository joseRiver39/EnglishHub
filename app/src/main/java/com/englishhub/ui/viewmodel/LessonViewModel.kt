package com.englishhub.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishhub.data.local.entity.Lesson
import com.englishhub.repository.LessonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LessonViewModel @Inject constructor(
    private val lessonRepository: LessonRepository
) : ViewModel() {

    private val _lessons = MutableStateFlow<List<Lesson>>(emptyList())
    val lessons: StateFlow<List<Lesson>> = _lessons

    private val _currentLesson = MutableStateFlow<Lesson?>(null)
    val currentLesson: StateFlow<Lesson?> = _currentLesson

    fun loadLessonsForLevel(nivel: String) {
        viewModelScope.launch {
            lessonRepository.checkAndPrepopulate()
            lessonRepository.getLessonsForLevel(nivel).collect { lessonList ->
                _lessons.value = lessonList
            }
        }
    }

    fun loadLessonDetail(id: String) {
        viewModelScope.launch {
            _currentLesson.value = lessonRepository.getLessonDetail(id)
        }
    }

    suspend fun getLessonById(lessonId: String): Lesson? {
        return lessonRepository.getLessonDetail(lessonId)
    }
}
