package com.example.interview1.data

import com.example.interview1.core.data.networking.mappedApiCall
import com.example.interview1.core.di.IoDispatcher
import com.example.interview1.core.domain.AppError
import com.example.interview1.core.domain.Result
import com.example.interview1.domain.DomainModel
import com.example.interview1.domain.DomainRepo
import kotlinx.coroutines.CoroutineDispatcher
import javax.inject.Inject

class RepoImpl @Inject constructor(
    private val api: ApiService,
    private val mapper: DataMapper,
    @param:IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : DomainRepo {

    override suspend fun getData(): Result<DomainModel, AppError> {
        return mappedApiCall(
            networkDispatcher = ioDispatcher,
            mapper = mapper
        ) {
            api.getItems()
        }
    }
}
