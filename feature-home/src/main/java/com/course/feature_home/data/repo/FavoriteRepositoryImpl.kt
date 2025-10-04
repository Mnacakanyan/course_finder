package com.course.feature_home.data.repo

import com.course.core_database.db.CourseDao
import com.course.feature_home.data.mapper.toEntity
import com.course.feature_home.domain.repo.FavoriteRepository
import com.course.feature_home.presentation.home.CourseUiModel
import com.course.feature_home.presentation.home.toUiModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FavoriteRepositoryImpl(
    private val dao: CourseDao
): FavoriteRepository {

    override suspend fun saveCourse(course: CourseUiModel) {
        dao.saveCourse(course.toEntity())
    }
    override suspend fun getSavedCourses(): Flow<List<CourseUiModel>> {
        return dao.getSavedCourses().map { it.map { entity -> entity.toUiModel()} }
    }

    override suspend fun deleteCourse(id: Int) {
        dao.deleteCourse(id)
    }
    override suspend fun getSavedIds(): List<Int> {
        return dao.getSavedIds()
    }
}