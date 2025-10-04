package com.course.core_rest.model

data class CourseListResponse(
    val courses: List<CourseResponse>
)

data class CourseResponse(
    val hasLike: Boolean?,
    val id: Int?,
    val price: String?,
    val publishDate: String?,
    val rate: String?,
    val startDate: String?,
    val text: String?,
    val title: String?
)