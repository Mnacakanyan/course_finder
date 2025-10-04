package com.course.feature_home.presentation.home

import com.course.core_database.db.CourseEntity

fun CourseEntity.toUiModel(): CourseUiModel {
    return CourseUiModel(
        id = id,
        title = title,
        description = text,
        price = price,
        hasLike = hasLike,
        rate = rate,
        startDate = startDate,
        publishDate = publishDate
    )
}