package com.blackhito.ui.di

import com.blackhito.ui.screens.list.ListViewModel
import com.blackhito.ui.screens.detail.DetailsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val uiModule = module {
    viewModelOf(::ListViewModel)
    viewModelOf(::DetailsViewModel)
}