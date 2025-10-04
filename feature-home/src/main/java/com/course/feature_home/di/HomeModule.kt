package com.course.feature_home.di

import com.course.core_database.di.databaseModule
import com.course.core_rest.ApiService
import com.course.core_rest.di.networkModule
import com.course.feature_home.data.repo.CourseRepositoryImpl
import com.course.feature_home.data.repo.FavoriteRepositoryImpl
import com.course.feature_home.domain.repo.CourseRepository
import com.course.feature_home.domain.repo.FavoriteRepository
import com.course.feature_home.presentation.home.CourseViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

private val viewModelModule = module {

    single<CourseRepository> { CourseRepositoryImpl(get<ApiService>()) }

    single<FavoriteRepository> { FavoriteRepositoryImpl(get()) }

    viewModel{
        CourseViewModel(get(), get())
    }
}

val homeModule = viewModelModule + databaseModule + networkModule


