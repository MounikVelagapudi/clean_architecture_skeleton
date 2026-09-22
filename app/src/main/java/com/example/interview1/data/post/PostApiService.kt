package com.example.interview1.data.post

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface PostApiService {

    @POST("https://jsonplaceholder.typicode.com/posts")
    suspend fun createPost(@Body request: CreatePostRequest): Response<PostResponseDto>
}
