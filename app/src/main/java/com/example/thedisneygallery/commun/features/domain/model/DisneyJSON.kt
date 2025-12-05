package com.example.thedisneygallery.commun.features.domain.model

data class DisneyJSON(
    val `data`: List<DisneyCharacter>,
    val info: Info
)

data class DisneyIDJSON(
    val data: DisneyCharacter,
    val info: Info
)
