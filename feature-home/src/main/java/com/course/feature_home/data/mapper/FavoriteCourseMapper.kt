package com.course.feature_home.data.mapper

import com.course.core_database.db.CourseEntity
import com.course.feature_home.presentation.home.CourseUiModel

internal fun CourseUiModel.toEntity(): CourseEntity {
    return CourseEntity(
        id = id,
        hasLike = true,
        price = price,
        publishDate = publishDate,
        rate = rate,
        startDate = startDate,
        text = description,
        title = title
    )
}