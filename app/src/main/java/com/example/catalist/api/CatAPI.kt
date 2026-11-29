package com.example.catalist.api

import com.example.catalist.model.dto.BreedDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface CatApiService {

    @GET("breeds")
    suspend fun getAllBreeds(): List<BreedDto>

    @GET("breeds/{breed_id}")
    suspend fun getBreedById(@Path("breed_id") breedId: String): BreedDto

    @GET("breeds/search")
    suspend fun searchBreeds(@Query("q") query: String): List<BreedDto>

    @GET("images/search")
    suspend fun getImagesForBreed(
        @Query("breed_ids") breedId: String,
        @Query("limit") limit: Int = 1
    ): List<ImageResponse>
}