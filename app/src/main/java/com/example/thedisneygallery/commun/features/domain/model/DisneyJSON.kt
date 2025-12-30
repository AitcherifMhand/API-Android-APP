package com.example.thedisneygallery.commun.features.domain.model

/**
 * Data class representing a DisneyAPI call response.
 */
data class DisneyJSON(
    val `data`: List<DisneyCharacter>,
    val info: Info
)

/**
 * Data class representing a Disney character used to fetch characters more accurately
 */
data class DisneyIDJSON(
    val data: DisneyCharacter,
    val info: Info
)
