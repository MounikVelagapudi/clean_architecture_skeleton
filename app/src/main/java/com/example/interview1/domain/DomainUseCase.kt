package com.example.interview1.domain

import com.example.interview1.core.domain.AppError
import com.example.interview1.core.domain.Result
import javax.inject.Inject

class DomainUseCase @Inject constructor(
    private val repo: DomainRepo
) {
    suspend operator fun invoke(): Result<DomainModel, AppError> {
       return repo.getData()
    }
}
