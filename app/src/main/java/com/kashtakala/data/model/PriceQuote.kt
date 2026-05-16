package com.kashtakala.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "price_quotes")
data class PriceQuote(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val designName: String,
    val customerName: String,
    val widthFt: Double,
    val heightFt: Double,
    val depthFt: Double,
    val woodType: String,
    val woodCostPerSqFt: Double,
    val laborCost: Double,
    val totalSqFt: Double,
    val totalCost: Double,
    val createdAt: Long = System.currentTimeMillis()
)
