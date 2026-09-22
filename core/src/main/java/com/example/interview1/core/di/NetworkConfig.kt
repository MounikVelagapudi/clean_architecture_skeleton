package com.example.interview1.core.di

import javax.inject.Qualifier

/** The app module provides these values, so :core stays free of app-specific config. */
@Qualifier
annotation class BaseUrl

@Qualifier
annotation class LoggingEnabled
