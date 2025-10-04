package com.course.feature_home.data.mapper

import com.course.core_rest.model.CourseListResponse
import com.course.core_rest.model.CourseResponse
import com.course.feature_home.domain.model.CourseDomainModel
import com.course.feature_home.domain.model.CourseModel

fun CourseListResponse.toDomain() : CourseDomainModel {
    return CourseDomainModel(
        courses = courses.map { it.toDomain() }
    )
}

fun CourseResponse.toDomain() : CourseModel {
    return CourseModel(
        hasLike = hasLike ?: false,
        id = id ?: 0,
        price = price?.replace(" ", "")?.toInt() ?: 0,
        publishDate = publishDate ?: "",
        rate = rate ?: "",
        startDate = startDate ?: "",
        text = text ?: "",
        title = title ?: ""
    )
}