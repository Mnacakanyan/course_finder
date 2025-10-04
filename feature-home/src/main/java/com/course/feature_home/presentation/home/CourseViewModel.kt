package com.course.feature_home.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.course.feature_home.domain.repo.CourseRepository
import com.course.feature_home.domain.repo.FavoriteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CourseViewModel(
    private val courseRepository: CourseRepository,
    private val favoriteRepository: FavoriteRepository
): ViewModel() {

    private val _courses = MutableStateFlow<HomeUiState>(HomeUiState.Empty)

    val courses: StateFlow<HomeUiState> = _courses.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Companion.WhileSubscribed(5000),
        initialValue = HomeUiState.Empty
    )

    private val favorites = MutableStateFlow<List<CourseUiModel>>(emptyList())
    val favoriteCourses: StateFlow<List<CourseUiModel>> = favorites.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Companion.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    init {
        loadData()
        loadFavorites()
    }

    fun saveCourse(course: CourseUiModel) {
        viewModelScope.launch {
            if (!course.hasLike) {
                favoriteRepository.saveCourse(course)
            } else {
                favoriteRepository.deleteCourse(course.id)
            }
            updateList(course)
        }
    }

    fun sortByPubDate() {
        viewModelScope.launch {
            val state = _courses.value as? HomeUiState.Success
            val sorted = state?.courses?.sortedByDescending { it.publishDate } ?: emptyList()
            _courses.update { state?.copy(sorted) ?: HomeUiState.Empty }
        }
    }


    private fun loadFavorites() {
        viewModelScope.launch {
            favoriteRepository.getSavedCourses().collect { favUiModel ->
                favorites.update { favUiModel }
            }
        }
    }


    private fun loadData() {
        viewModelScope.launch {
            _courses.update { HomeUiState.Loading }
            try {
                val remote = courseRepository.getCourses().toUiModel()
                val savedIds = favoriteRepository.getSavedIds()
                val merged = remote.courses.map { item ->
                    if (item.id in savedIds) item.copy(hasLike = true) else item
                }
                _courses.update { HomeUiState.Success(merged) }
            } catch (e: Exception) {
                _courses.update { HomeUiState.Error(e.message ?: "Unknown error") }
            }
        }
    }

    private fun updateList(course: CourseUiModel) {
        viewModelScope.launch {
            val state = _courses.value as? HomeUiState.Success
            val newCourses = state?.courses?.map {
                if (it.id == course.id) {
                    it.copy(hasLike = !it.hasLike)
                } else {
                    it
                }
            } ?: emptyList()
            _courses.update { state?.copy(newCourses) ?: HomeUiState.Empty }
        }
    }

}