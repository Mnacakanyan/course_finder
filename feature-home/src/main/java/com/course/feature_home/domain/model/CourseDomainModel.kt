package com.course.feature_home.domain.model

data class CourseDomainModel(
    val courses: List<CourseModel>

)

data class CourseModel(
    val hasLike: Boolean,
    val id: Int,
    val price: Int,
    val publishDate: String,
    val rate: String,
    val startDate: String,
    val text: String,
    val title: String
)