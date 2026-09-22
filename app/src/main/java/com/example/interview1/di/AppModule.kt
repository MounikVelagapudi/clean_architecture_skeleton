package com.example.interview1.di

import com.example.interview1.BuildConfig
import com.example.interview1.core.di.BaseUrl
import com.example.interview1.core.di.LoggingEnabled
import com.example.interview1.data.ApiService
import com.example.interview1.data.RepoImpl
import com.example.interview1.data.post.PostApiService
import com.example.interview1.data.post.PostRepoImpl
import com.example.interview1.domain.DomainRepo
import com.example.interview1.domain.post.PostRepo
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.create
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    abstract fun bindDomainRepo(impl: RepoImpl): DomainRepo

    @Binds
    abstract fun bindPostRepo(impl: PostRepoImpl): PostRepo

    companion object {
        @Provides
        @BaseUrl
        fun provideBaseUrl(): String = BuildConfig.BASE_URL

        @Provides
        @LoggingEnabled
        fun provideLoggingEnabled(): Boolean = BuildConfig.ENABLE_LOGGING

        @Provides
        @Singleton
        fun provideApiService(retrofit: Retrofit): ApiService = retrofit.create()

        @Provides
        @Singleton
        fun providePostApiService(retrofit: Retrofit): PostApiService = retrofit.create()
    }
}
