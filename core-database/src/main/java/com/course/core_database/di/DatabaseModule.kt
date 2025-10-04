package com.course.core_database.di

import androidx.room.Room
import com.course.core_database.db.CourseDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val databaseModule = module {

    single {
        Room.databaseBuilder(
            androidContext(),
            CourseDatabase::class.java,
            "course_database"
        ).build()
    }

    single {
        get<CourseDatabase>().courseDao()
    }
}