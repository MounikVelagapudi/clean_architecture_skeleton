package com.example.interview1.domain.post

import com.example.interview1.core.domain.AppError
import com.example.interview1.core.domain.Result

interface PostRepo {
    suspend fun createPost(title: String, body: String, userId: Int): Result<Post, AppError>
}
