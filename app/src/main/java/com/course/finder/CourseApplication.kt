package com.course.finder

import android.app.Application
import com.course.feature_home.di.homeModule
import com.course.feature_login.di.loginModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class CourseApplication: Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@CourseApplication)
            modules(homeModule + loginModule)
        }

    }
}