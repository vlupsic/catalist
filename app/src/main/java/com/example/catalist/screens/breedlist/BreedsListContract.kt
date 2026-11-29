package com.example.catalist.screens.breedlist

import com.example.catalist.model.dto.BreedWithImage

sealed interface BreedsListEvent {
    object LoadBreeds : BreedsListEvent
}

data class BreedsListState(
    val isLoading: Boolean = false,
    val breeds: List<BreedWithImage> = emptyList(),
    val error: String? = null
)
