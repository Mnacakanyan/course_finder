package com.course.feature_home.presentation.home

import com.course.feature_home.domain.model.CourseDomainModel
import com.course.feature_home.domain.model.CourseModel
import java.text.NumberFormat
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

data class CourseListUiModel(
    val courses: List<CourseUiModel>
)

data class CourseUiModel(
    val id: Int,
    val title: String,
    val description: String,
    val price: String,
    val hasLike: Boolean,
    val rate: String,
    val startDate: String,
    val publishDate: String
)


fun CourseDomainModel.toUiModel(): CourseListUiModel {
    return CourseListUiModel(
        courses = courses.map { it.toUiModel() }
    )

}

fun CourseModel.toUiModel(): CourseUiModel {
    val formattedPrice = NumberFormat.getNumberInstance(Locale("ru", "RU")).format(price)

    return CourseUiModel(
        id = id,
        title = title,
        price = "$formattedPrice ₽",
        hasLike = hasLike,
        rate = rate,
        startDate = formatDate(startDate),
        publishDate = formatDate(publishDate),
        description = text,
    )
}

private fun formatDate(dateString: String): String {
    if (dateString.isBlank()) {
        return ""
    }

    return try {
        val inputFormatter = DateTimeFormatter.ISO_LOCAL_DATE
        val outputFormatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale("ru"))
        val date = LocalDate.parse(dateString, inputFormatter)
        date.format(outputFormatter)
    } catch (_: Exception) {
        dateString
    }
}