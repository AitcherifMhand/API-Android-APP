package com.example.thedisneygallery.commun.features.domain.model

data class Info(
    val count: Int,
    val nextPage: String?,
    val previousPage: String?,
    val totalPages: Int
)