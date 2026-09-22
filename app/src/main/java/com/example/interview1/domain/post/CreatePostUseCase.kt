package com.example.interview1.domain.post

import com.example.interview1.core.domain.AppError
import com.example.interview1.core.domain.Result
import javax.inject.Inject

class CreatePostUseCase @Inject constructor(
    private val repo: PostRepo
) {
    suspend operator fun invoke(title: String, body: String, userId: Int): Result<Post, AppError> =
        repo.createPost(title, body, userId)
}
