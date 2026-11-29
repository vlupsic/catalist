package com.example.catalist.screens.breeddetails

import com.example.catalist.model.dto.BreedDtoWithImage

sealed interface BreedDetailsEvent {
    data class LoadBreed(val breedId: String) : BreedDetailsEvent
}

data class BreedDetailsScreenState(
    val isLoading: Boolean = false,
    val breed: BreedDtoWithImage? = null,
    val error: String? = null
)
