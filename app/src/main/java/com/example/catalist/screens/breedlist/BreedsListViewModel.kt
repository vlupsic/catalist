package com.example.catalist.screens.breeds

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.catalist.model.dto.BreedWithImage
import com.example.catalist.repository.CatRepository
import com.example.catalist.screens.breedlist.BreedsListEvent
import com.example.catalist.screens.breedlist.BreedsListState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BreedsListViewModel @Inject constructor(
    private val repository: CatRepository
) : ViewModel() {

    private val _state = MutableStateFlow(BreedsListState())
    val state: StateFlow<BreedsListState> = _state

    private fun fetchBreeds() {
        if (_state.value.breeds.isNotEmpty()) return
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            repository.getAllBreeds()
                .onSuccess { breedDtos ->
                    breedDtos.forEach {
                        println("Breed: ${it.name}, refImageId: ${it.reference_image_id}")
                    }
                    val mapped: List<BreedWithImage> = breedDtos.map { breed ->
                        BreedWithImage(
                            id = breed.id,
                            name = breed.name,
                            description = breed.description.take(250),
                            imageUrl = breed.reference_image_id?.let {
                                "https://cdn2.thecatapi.com/images/$it.jpg"
                            },
                            altNames = breed.altNames,
                            temperament = breed.temperament
                        )
                    }
                    _state.value = _state.value.copy(
                        breeds = mapped,
                        isLoading = false,
                        error = null
                    )
                }
                .onFailure { e ->
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = e.message ?: "Unknown error"
                    )
                }
        }
    }

    fun onEvent(event: BreedsListEvent) {
        when (event) {
            is BreedsListEvent.LoadBreeds -> {
                fetchBreeds()
            }
        }
    }
}
