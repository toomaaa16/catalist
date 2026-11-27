package com.example.catalist.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class ImageResponseDtoItem(
    val height: Int,
    val id: String,
    val url: String,
    val width: Int
)