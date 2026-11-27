package com.example.catalist

import android.app.Application
import com.example.catalist.data.repository.CatRepositoryImpl
import com.example.catalist.core.network.KtorFactory
import com.example.catalist.domain.repository.CatRepository
import com.example.catalist.screens.details.DetailsViewModel
import com.example.catalist.screens.list.ListViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

class BaseApp: Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@BaseApp)
            modules(
                appModule
            )
        }
    }
}

val appModule = module {

    single<CatRepository> {
        CatRepositoryImpl(
            client = KtorFactory.build()
        )
    }

    viewModel {
        DetailsViewModel(
            repo = get(),
            savedStateHandle = get()
        )
    }

    viewModel {
        ListViewModel(
            repo = get()
        )
    }

}