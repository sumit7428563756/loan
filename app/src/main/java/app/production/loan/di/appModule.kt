package app.production.loan.di

import app.production.loan.network.ktorClient.KtorClient
import app.production.loan.network.repository.LoanRepository

import org.koin.androidx.viewmodel.dsl.viewModel

import org.koin.dsl.module


val appModule = module {

    single { KtorClient.httpClient }

    // Provide Repositories
    single { LoanRepository(get()) }

    // Provide ViewModel
    viewModel { app.production.loan.network.viewModel.ViewModel(get()) }
}