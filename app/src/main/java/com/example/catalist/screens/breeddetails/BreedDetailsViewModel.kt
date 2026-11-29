package com.example.catalist.screens.breeddetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.catalist.repository.CatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BreedDetailsViewModel @Inject constructor(
    private val repository: CatRepository
) : ViewModel() {

    private val _state = MutableStateFlow(BreedDetailsScreenState())
    val state: StateFlow<BreedDetailsScreenState> = _state

    fun onEvent(event: BreedDetailsEvent) {
        when (event) {
            is BreedDetailsEvent.LoadBreed -> loadBreedById(event.breedId)
        }
    }

    private fun loadBreedById(breedId: String) {
        viewModelScope.launch {
            val currentBreed = _state.value.breed
            if (currentBreed != null && currentBreed.breed.id == breedId) return@launch
            _state.value = _state.value.copy(isLoading = true, error = null)

            val result = repository.getBreedWithImageById(breedId)
            if (result.isSuccess) {
                val breedWithImage = result.getOrNull()
                if (breedWithImage != null) {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        breed = breedWithImage
                    )
                } else {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = "Breed not found"
                    )
                }
            } else {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = result.exceptionOrNull()?.message ?: "Unknown error"
                )
            }
        }
    }
}
