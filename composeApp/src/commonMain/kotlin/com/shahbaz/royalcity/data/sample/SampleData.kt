package com.shahbaz.royalcity.data.sample

import com.shahbaz.royalcity.domain.model.Region
import com.shahbaz.royalcity.domain.model.Speciality
import com.shahbaz.royalcity.domain.model.Villa
import com.shahbaz.royalcity.ui.theme.FaIcons

val sampleVillas = listOf(
    Villa(
        id = "1",
        name = "Villa Luna",
        imageUrl = "https://plus.unsplash.com/premium_photo-1748499237751-608b1e787d76?w=800&q=80",
        pricePerDay = "Rs.240",
        country = "GREECE",
        environment = "MOUNTAINS",
        guests = 11,
        bedrooms = 6,
        bathrooms = 10,
        areaSqm = 400
    ),
    Villa(
        id = "2",
        name = "Villa Tosco",
        imageUrl = "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?w=800&q=80",
        pricePerDay = "Rs.300",
        country = "ITALY",
        environment = "MOUNTAINS",
        guests = 8,
        bedrooms = 8,
        bathrooms = 12,
        areaSqm = 450
    ),
    Villa(
        id = "3",
        name = "Aphrodite",
        imageUrl = "https://images.unsplash.com/photo-1556909114-f6e7ad7d3136?w=800&q=80",
        pricePerDay = "Rs.200",
        country = "GREECE",
        environment = "SEASIDE",
        guests = 12,
        bedrooms = 6,
        bathrooms = 6,
        areaSqm = 500
    )
)

val sampleRegions = listOf(
    Region(
        id = "1",
        name = "Mountains",
        imageUrl = "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?w=800&q=80",
        propertiesCount = 5
    ),
    Region(
        id = "2",
        name = "Coastline",
        imageUrl = "https://images.unsplash.com/photo-1477959858617-67f85cf4f1df?w=800&q=80",
        propertiesCount = 4
    )
)

val sampleSpecialities = listOf(
    Speciality(
        id = "1",
        icon = FaIcons.Seafront,
        title = "Seafront",
        description = "Ocean-facing stays"
    ),
    Speciality(
        id = "2",
        icon = FaIcons.PetFriendly,
        title = "Pet Friendly",
        description = "Pets are welcome"
    ),
    Speciality(
        id = "3",
        icon = FaIcons.ElectricCar,
        title = "Electric Car",
        description = "EV charging onsite"
    ),
    Speciality(
        id = "4",
        icon = FaIcons.Fitness,
        title = "Fitness/Gym",
        description = "Fully equipped gym"
    )
)