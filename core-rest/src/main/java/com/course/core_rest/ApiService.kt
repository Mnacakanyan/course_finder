package com.course.core_rest

import com.course.core_rest.model.CourseListResponse
import retrofit2.http.GET
import retrofit2.http.Url

interface ApiService {

    @GET
    suspend fun getCourses(@Url url: String): CourseListResponse
}