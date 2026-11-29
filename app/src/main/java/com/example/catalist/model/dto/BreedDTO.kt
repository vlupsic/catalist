package com.example.catalist.model.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BreedDto(
    val id: String,
    val name: String,
    @SerialName("alt_names") val altNames: String? = null,
    val description: String,
    val temperament: String,
    @SerialName("origin") val origin: String? = null,
    @SerialName("life_span") val lifeSpan: String? = null,
    val weight: Weight? = null,
    @SerialName("wikipedia_url") val wikipediaUrl: String? = null,
    @SerialName("rare") val isRare: Int? = null,
    @SerialName("adaptability") val adaptability: Int? = null,
    @SerialName("affection_level") val affectionLevel: Int? = null,
    @SerialName("child_friendly") val childFriendly: Int? = null,
    @SerialName("dog_friendly") val dogFriendly: Int? = null,
    @SerialName("energy_level") val energyLevel: Int? = null,
    val grooming: Int? = null,
    @SerialName("health_issues") val healthIssues: Int? = null,
    val intelligence: Int? = null,
    @SerialName("shedding_level") val sheddingLevel: Int? = null,
    @SerialName("social_needs") val socialNeeds: Int? = null,
    @SerialName("stranger_friendly") val strangerFriendly: Int? = null,
    val vocalisation: Int? = null,
    val reference_image_id: String? = null
)

@Serializable
data class Weight(
    val imperial: String,
    val metric: String
)

data class BreedWithImage(
    val id: String,
    val name: String,
    val description: String,
    val imageUrl: String?,
    val altNames: String? = null,
    val temperament: String
)

data class BreedDtoWithImage(
    val breed: BreedDto,
    val imageUrl: String?
)


