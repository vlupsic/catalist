package com.example.catalist.screens.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.catalist.repository.CatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(FlowPreview::class)
@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repository: CatRepository
) : ViewModel() {

    private val _query = MutableStateFlow("")
    private val _state = MutableStateFlow(SearchScreenState())
    val state: StateFlow<SearchScreenState> = _state

    init {
        _query
            .debounce(500)
            .distinctUntilChanged()
            .onEach { query ->
                if (query.isNotBlank()) {
                    searchBreeds(query)
                } else {
                    _state.value = _state.value.copy(breeds = emptyList(), noResults = false)
                }
            }
            .launchIn(viewModelScope)
    }

    fun onEvent(event: SearchEvent) {
        when (event) {
            is SearchEvent.OnSearchQueryChange -> {
                _query.value = event.query
                _state.value = _state.value.copy(query = event.query)
            }
            is SearchEvent.OnSearch -> Unit
        }
    }

    private fun searchBreeds(query: String) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null, noResults = false)

            val result = repository.searchBreeds(query)

            result.onSuccess { breeds ->
                _state.value = _state.value.copy(
                    breeds = breeds,
                    isLoading = false,
                    noResults = breeds.isEmpty()
                )
            }.onFailure { exception ->
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = exception.message ?: "An error occurred"
                )
            }
        }
    }
}
