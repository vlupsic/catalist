package com.example.catalist.repository


import com.example.catalist.api.CatApiService
import com.example.catalist.model.dto.BreedDto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.example.catalist.model.dto.BreedDtoWithImage
import javax.inject.Inject

class CatRepositoryImpl @Inject constructor(
    private val apiService: CatApiService
) : CatRepository {

    override suspend fun getAllBreeds(): Result<List<BreedDto>> = withContext(Dispatchers.IO) {
        return@withContext try {
            val response = apiService.getAllBreeds()
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun searchBreeds(query: String): Result<List<BreedDto>> = withContext(Dispatchers.IO) {
        return@withContext try {
            val response = apiService.searchBreeds(query)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getBreedById(breedId: String): Result<BreedDto> = withContext(Dispatchers.IO) {
        return@withContext try {
            val response = apiService.getBreedById(breedId)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getBreedWithImageById(breedId: String): Result<BreedDtoWithImage> = withContext(Dispatchers.IO) {
        try {
            val breed = apiService.getBreedById(breedId)
            val images = apiService.getImagesForBreed(breedId, limit = 1)
            val imageUrl = images.firstOrNull()?.url
            Result.success(BreedDtoWithImage(breed, imageUrl))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

}
