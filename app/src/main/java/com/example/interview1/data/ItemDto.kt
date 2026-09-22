package com.example.interview1.data


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ItemDto(
    @SerialName("id")
    val id: Int?,
    @SerialName("name")
    val name: Int?,
) {

}