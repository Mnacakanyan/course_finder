package com.course.feature_home.domain.repo

import com.course.feature_home.domain.model.CourseDomainModel

interface CourseRepository {

    suspend fun getCourses(): CourseDomainModel
}