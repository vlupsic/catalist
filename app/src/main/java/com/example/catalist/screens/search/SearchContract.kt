package com.example.catalist.screens.search

import com.example.catalist.model.dto.BreedDto

sealed interface SearchEvent {
    data class OnSearchQueryChange(val query: String) : SearchEvent
    object OnSearch : SearchEvent
}

data class SearchScreenState(
    val isLoading: Boolean = false,
    val breeds: List<BreedDto> = emptyList(),
    val query: String = "",
    val error: String? = null,
    val noResults: Boolean = false
)
