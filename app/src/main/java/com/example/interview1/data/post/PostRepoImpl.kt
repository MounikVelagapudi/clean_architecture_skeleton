package com.example.interview1.data.post

import com.example.interview1.core.data.networking.mappedApiCall
import com.example.interview1.core.di.IoDispatcher
import com.example.interview1.core.domain.AppError
import com.example.interview1.core.domain.Result
import com.example.interview1.domain.post.Post
import com.example.interview1.domain.post.PostRepo
import kotlinx.coroutines.CoroutineDispatcher
import javax.inject.Inject

class PostRepoImpl @Inject constructor(
    private val api: PostApiService,
    private val mapper: PostMapper,
    @param:IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : PostRepo {

    override suspend fun createPost(title: String, body: String, userId: Int): Result<Post, AppError> {
        return mappedApiCall(
            networkDispatcher = ioDispatcher,
            mapper = mapper
        ) {
            api.createPost(CreatePostRequest(title = title, body = body, userId = userId))
        }
    }
}
