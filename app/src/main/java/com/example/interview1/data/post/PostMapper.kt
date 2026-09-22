package com.example.interview1.data.post

import com.example.interview1.core.domain.Mapper
import com.example.interview1.domain.post.Post
import javax.inject.Inject

class PostMapper @Inject constructor() : Mapper<PostResponseDto, Post> {
    override suspend fun map(input: PostResponseDto): Post = Post(
        id = input.id ?: 0,
        title = input.title.orEmpty(),
        body = input.body.orEmpty()
    )
}
