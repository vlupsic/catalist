package com.example.catalist.screens.breeddetails

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil3.compose.rememberAsyncImagePainter
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn


@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BreedDetailsScreen(
    breedId: String,
    modifier: Modifier = Modifier,
    viewModel: BreedDetailsViewModel = hiltViewModel()
) {
    LaunchedEffect(breedId) {
        viewModel.onEvent(BreedDetailsEvent.LoadBreed(breedId))
    }

    val state = viewModel.state.collectAsState().value
    val breed = state.breed?.breed
    val imageUrl = state.breed?.imageUrl
    val context = LocalContext.current

    when {
        state.isLoading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        state.error != null -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = state.error ?: "Unknown error")
            }
        }

        breed != null -> {
            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    imageUrl?.let {
                        Image(
                            painter = rememberAsyncImagePainter(it),
                            contentDescription = breed.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                        )
                    }
                }

                item {
                    Text(
                        breed.name,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                }

                item {
                    breed.altNames?.takeIf { it.isNotBlank() }?.let {
                        Text(text = "Also known as: $it")
                    }
                }

                item {
                    Text(text = breed.description)
                }

                item {
                    Text(text = "Temperament:", style = MaterialTheme.typography.titleMedium)
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        breed.temperament.split(",").map { it.trim() }.take(5).forEach { trait ->
                            AssistChip(onClick = {}, label = { Text(trait) })
                        }
                    }
                }

                breed.origin?.let {
                    item { Text(text = "Origin: $it") }
                }

                breed.lifeSpan?.let {
                    item { Text(text = "Life Span: $it years") }
                }

                breed.weight?.let {
                    item { Text(text = "Weight: ${it.metric} kg") }
                }

                breed.isRare?.let {
                    if (it > 0) {
                        item {
                            Text(
                                text = "Rarity: Rare",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }

                item {
                    Text(text = "Behavioral Traits", style = MaterialTheme.typography.titleMedium)
                }

                item { TraitRating("Adaptability", breed.adaptability) }
                item { TraitRating("Affection Level", breed.affectionLevel) }
                item { TraitRating("Child Friendly", breed.childFriendly) }
                item { TraitRating("Dog Friendly", breed.dogFriendly) }
                item { TraitRating("Energy Level", breed.energyLevel) }
                item { TraitRating("Grooming", breed.grooming) }
                item { TraitRating("Health Issues", breed.healthIssues) }
                item { TraitRating("Intelligence", breed.intelligence) }
                item { TraitRating("Shedding Level", breed.sheddingLevel) }
                item { TraitRating("Social Needs", breed.socialNeeds) }
                item { TraitRating("Stranger Friendly", breed.strangerFriendly) }
                item { TraitRating("Vocalisation", breed.vocalisation) }

                breed.wikipediaUrl?.let { url ->
                    item {
                        Button(
                            onClick = {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                                context.startActivity(intent)
                            },
                            modifier = Modifier.padding(top = 16.dp)
                        ) {
                            Text("Wikipedia")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TraitRating(name: String, rating: Int?) {
    if (rating == null) return
    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Text(text = name, style = MaterialTheme.typography.bodyMedium)
        LinearProgressIndicator(progress = rating / 5f, modifier = Modifier.fillMaxWidth())
    }
}
