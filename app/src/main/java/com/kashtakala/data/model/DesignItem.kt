package com.kashtakala.data.model

data class DesignItem(
    val id: Int,
    val name: String,
    val category: String,          // Sofa, Bed, Cabinet, Table, Chair
    val description: String,
    val imageResId: Int,           // drawable resource
    val woodTypes: List<String>,   // e.g. ["Teak", "Plywood", "MDF"]
    val baseWidthFt: Double,       // default width in feet
    val baseHeightFt: Double,      // default height in feet
    val baseDepthFt: Double,       // default depth in feet
    var isFavorite: Boolean = false
)
