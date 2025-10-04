package com.course.feature_home.presentation.home

data class Course(
    val title: String,
    val description: String,
    val price: String,
    val hasLike: Boolean,
    val rate: String,
    val startDate: String,
    val publishDate: String
)