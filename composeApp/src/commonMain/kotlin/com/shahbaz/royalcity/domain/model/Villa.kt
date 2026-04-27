package com.shahbaz.royalcity.domain.model

data class Villa(
    val id: String,
    val name: String,
    val imageUrl: String,
    val pricePerDay: String,
    val country: String,
    val environment: String,
    val guests: Int,
    val bedrooms: Int,
    val bathrooms: Int,
    val areaSqm: Int
)