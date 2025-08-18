package com.example.pecori.di

import android.content.Context
import com.example.pecori.api.PecoriAPI
import com.example.pecori.datastore.AccountDataStore
import com.example.pecori.datastore.AccountDataStoreImpl
import com.example.pecori.repository.AccountRepository
import com.example.pecori.repository.AccountRepositoryImpl
import com.example.pecori.repository.ArticleRepository
import com.example.pecori.repository.ArticleRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
class RepositoryModule {
    @Singleton
    @Provides
    fun provideAccountRepository(api: PecoriAPI, dataStore: AccountDataStore): AccountRepository =
        AccountRepositoryImpl(api = api, dataStore = dataStore)


    @Singleton
    @Provides
    fun provideAccountDataStore(
        @ApplicationContext context: Context,
    ): AccountDataStore = AccountDataStoreImpl(context)

    @Singleton
    @Provides
    fun provideArticleListRepository(
        api: PecoriAPI,
        dataStore: AccountDataStore
    ): ArticleRepository =
        ArticleRepositoryImpl(api = api, dataStore = dataStore)
}
