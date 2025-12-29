package com.example.thedisneygallery.commun.features.domain.model

/**
 * Data class representing information about the API response.
 * used in the response json, no real use except not breaking the api json response
 * could be used in pagination, not implemented
 */
data class Info(
    val count: Int,
    val nextPage: String?,
    val previousPage: String?,
    val totalPages: Int
)