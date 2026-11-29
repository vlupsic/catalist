package com.example.catalist.navigation

object Routes {
    const val BreedsList = "breeds_list"
    const val BreedDetails = "breed_details/{breedId}"
    const val Search = "search"

    fun breedDetailsRoute(breedId: String): String = "breed_details/$breedId"
}

