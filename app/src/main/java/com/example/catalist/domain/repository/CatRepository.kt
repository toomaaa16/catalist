package com.example.catalist.domain.repository

import com.example.catalist.data.dto.CatListResponseItemDto
import com.example.catalist.data.dto.ImageResponseDtoItem

interface CatRepository {

    suspend fun getAllBreeds(): Result<List<CatListResponseItemDto>>

    suspend fun searchBreeds(query: String): Result<List<CatListResponseItemDto>>

    suspend fun getBreedBy(id: String): Result<CatListResponseItemDto>

    suspend fun getCatImageById(id: String): Result<List<ImageResponseDtoItem>>
}