package com.example.interview1.data.post

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** Body sent with the POST request. */
@Serializable
data class CreatePostRequest(
    @SerialName("title") val title: String,
    @SerialName("body") val body: String,
    @SerialName("userId") val userId: Int,
)

@Serializable
data class PostResponseDto(
    @SerialName("id") val id: Int?,
    @SerialName("title") val title: String?,
    @SerialName("body") val body: String?,
    @SerialName("userId") val userId: Int?,
)
