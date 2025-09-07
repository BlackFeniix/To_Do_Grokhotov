package com.blackhito.data.di

import androidx.room.Room
import com.blackhito.data.dataSource.room.TodoDatabase
import com.blackhito.data.repositoryImpl.TodoRepository
import com.blackhito.domain.repository.IToDoRepository
import org.koin.android.ext.koin.androidApplication
import org.koin.dsl.module

val dataModule = module {
    single {
        Room.databaseBuilder(
            androidApplication(),
            TodoDatabase::class.java,
            "todo.db"
        )
            .build()
    }
    single { get<TodoDatabase>().noteDao() }
    single<IToDoRepository> { TodoRepository(get()) }
}