package com.course.feature_home.presentation.home

sealed class HomeUiState {
    data object Empty : HomeUiState()
    data object Loading : HomeUiState()
    data class Success(val courses: List<CourseUiModel>) : HomeUiState()
    data class Error(val message: String) : HomeUiState()

}