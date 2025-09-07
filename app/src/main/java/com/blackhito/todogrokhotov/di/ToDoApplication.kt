package com.blackhito.todogrokhotov.di

import android.app.Application
import com.blackhito.data.di.dataModule
import com.blackhito.ui.di.uiModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class ToDoApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@ToDoApplication)
            modules(listOf(uiModule, dataModule))
        }
    }
}