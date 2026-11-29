package com.example.catalist.screens.breedlist

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.catalist.screens.breeds.BreedsListViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BreedsListScreen(
    viewModel: BreedsListViewModel = hiltViewModel(),
    onBreedClick: (String) -> Unit,
    onSearchClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.onEvent(BreedsListEvent.LoadBreeds)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cat Breeds") },
                actions = {
                    IconButton(onClick = onSearchClick) {
                        Icon(Icons.Filled.Search, contentDescription = "Search")
                    }
                }
            )
        },
        modifier = modifier
    ) { paddingValues ->

        when {
            state.isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            state.error != null -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = state.error ?: "Unknown error")
                }
            }

            else -> {
                LazyColumn(
                    contentPadding = paddingValues,
                    modifier = Modifier.padding(vertical = 8.dp)
                ) {
                    items(state.breeds) { breed ->
                        BreedListItem(
                            breed = breed,
                            onClick = { onBreedClick(breed.id) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}
