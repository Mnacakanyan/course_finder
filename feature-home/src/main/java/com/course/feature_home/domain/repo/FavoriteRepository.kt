package com.course.feature_home.domain.repo

import com.course.feature_home.presentation.home.CourseUiModel
import kotlinx.coroutines.flow.Flow

interface FavoriteRepository {
    suspend fun saveCourse(course: CourseUiModel)
    suspend fun getSavedCourses(): Flow<List<CourseUiModel>>
    suspend fun deleteCourse(id: Int)
    suspend fun getSavedIds(): List<Int>

}