package com.electrohub.fixly.data.model

data class Review(
    val id: String,
    val customerName: String,
    val rating: Double,
    val comment: String,
    val date: String
)

enum class ProviderAvailability(val displayName: String) {
    AVAILABLE_TODAY("Available Today"),
    AVAILABLE_TOMORROW("Available Tomorrow"),
    BUSY("Busy")
}

enum class SortOption(val displayName: String) {
    NEAREST("Nearest First"),
    HIGHEST_RATED("Highest Rated"),
    LOWEST_PRICE("Lowest Price First"),
    MOST_POPULAR("Most Reviewed")
}

data class FilterOptions(
    val categoryId: String = "all",
    val verifiedOnly: Boolean = false,
    val availableTodayOnly: Boolean = false,
    val maxDistanceKm: Float = 25f,
    val maxPriceUGX: Long = 200000L,
    val sortOption: SortOption = SortOption.NEAREST,
    val selectedLocation: String = "Kampala, Uganda"
)
