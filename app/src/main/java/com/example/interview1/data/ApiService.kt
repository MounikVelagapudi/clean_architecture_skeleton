package com.example.interview1.data

import com.example.interview1.core.domain.AppError
import com.example.interview1.core.domain.Result
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("api")
    suspend fun getItems(
        @Query(value = "api_key") api_key: String = "",
    ): Response<ItemDto>
}
