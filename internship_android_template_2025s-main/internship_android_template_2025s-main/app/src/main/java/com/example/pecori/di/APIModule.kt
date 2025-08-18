package com.example.pecori.di

import com.example.pecori.BuildConfig
import com.example.pecori.api.PecoriAPI
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import timber.log.Timber

@InstallIn(SingletonComponent::class)
@Module
class APIModule {
    @Singleton
    @Provides
    fun providePecoriAPI(retrofit: Retrofit): PecoriAPI {
        return retrofit.create(PecoriAPI::class.java)
    }

    @Singleton
    @Provides
    fun provideRetrofit(client: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BuildConfig.PECORI_API_BASE_URL)
            .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
            .client(client)
            .build()
    }

    @Singleton
    @Provides
    fun provideOkhttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(
                HttpLoggingInterceptor {
                    Timber.tag("API").d(it)
                }.apply {
                    level = HttpLoggingInterceptor.Level.BODY
                },
            )
            .addInterceptor {
                val request =
                    it.request().newBuilder()
                        .addHeader("X-API-Key", BuildConfig.API_KEY)
                return@addInterceptor it.proceed(request.build())
            }
            .build()
    }
}
