package com.example.interview1.domain

import com.example.interview1.core.domain.AppError
import com.example.interview1.core.domain.Result

interface DomainRepo {

    suspend fun getData(): Result<DomainModel, AppError>
}
