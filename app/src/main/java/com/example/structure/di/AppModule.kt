package com.example.structure.di

import android.content.Context
import androidx.datastore.core.DataStore
import com.example.structure.BuildConfig
import com.example.structure.data.database.datastore.AppSettings
import com.example.structure.data.database.datastore.dataStore
import com.example.structure.data.database.remote.AuthApiService
import com.example.structure.data.database.remote.AuthInterceptor
import com.example.structure.data.repository.AuthRepositoryImpl
import com.example.structure.domain.repository.AuthRepository
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.Cache
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AppModule {

    @Singleton
    @Provides
    fun provideAuthRepository(authApiService: AuthApiService): AuthRepository {
        return AuthRepositoryImpl(authApiService)
    }

    @Provides
    @Singleton
    fun provideAuthApiServices(
        retrofit: Retrofit.Builder,
        @Named("noAuthInterceptor") client: OkHttpClient
    ): AuthApiService {
        return retrofit.client(client).build().create(AuthApiService::class.java)
    }

    @Singleton
    @Provides
    fun provideRetrofitBuilder(): Retrofit.Builder {
        val json = Json { ignoreUnknownKeys = true }
        val contentType = "application/json".toMediaType()
        return Retrofit.Builder().addConverterFactory(json.asConverterFactory(contentType))
            .baseUrl(BuildConfig.BASE_URL)
    }

    @Provides
    fun provideOkkHttpBuilder(): OkHttpClient.Builder {
        return OkHttpClient.Builder().readTimeout(1, TimeUnit.MINUTES)
            .writeTimeout(1, TimeUnit.MINUTES)
    }

    @Provides
    @Singleton
    @Named("authInterceptor")
    fun provideAuthInterceptorClient(
        @ApplicationContext context: Context,
        interceptor: AuthInterceptor
    ): OkHttpClient {
        val cacheSize = 10 * 1024 * 1024L
        val cache = Cache(context.cacheDir, cacheSize)
        return OkHttpClient.Builder()
            .readTimeout(1, TimeUnit.MINUTES)
            .writeTimeout(1, TimeUnit.MINUTES)
            .cache(cache)
            .addInterceptor(interceptor)
            .build()
    }

    @Provides
    @Singleton
    @Named("noAuthInterceptor")
    fun provideNoAuthInterceptorClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .readTimeout(1, TimeUnit.MINUTES)
            .writeTimeout(1, TimeUnit.MINUTES)
            .build()
    }

    @Provides
    @Singleton
    fun provideDataStore(@ApplicationContext context: Context): DataStore<AppSettings> {
        return context.dataStore
    }
}