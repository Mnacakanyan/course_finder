package com.course.feature_home.data.repo

import com.course.core_rest.ApiService
import com.course.feature_home.data.mapper.toDomain
import com.course.feature_home.domain.model.CourseDomainModel
import com.course.feature_home.domain.repo.CourseRepository

class CourseRepositoryImpl(
    private val api: ApiService
): CourseRepository {

    companion object {
        private const val URL = "https://drive.usercontent.google.com/u/0/uc?id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q&export=download"
    }

    override suspend fun getCourses(): CourseDomainModel {
        return api.getCourses(URL).toDomain()
    }
}