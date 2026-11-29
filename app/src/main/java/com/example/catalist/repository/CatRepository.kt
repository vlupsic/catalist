package com.example.catalist.repository


import com.example.catalist.model.dto.BreedDto
import com.example.catalist.model.dto.BreedDtoWithImage

interface CatRepository {

    suspend fun getAllBreeds(): Result<List<BreedDto>>

    suspend fun searchBreeds(query: String): Result<List<BreedDto>>

    suspend fun getBreedById(breedId: String): Result<BreedDto>

    suspend fun getBreedWithImageById(breedId: String): Result<BreedDtoWithImage>

}
