package com.kashtakala.utils

import kotlin.math.roundToInt

/**
 * Calculates wood material requirements based on furniture dimensions.
 * All dimensions are in feet.
 */
object MaterialEstimator {

    /**
     * Calculates total surface area (sq ft) of wood panels needed.
     * Uses a box-surface formula with a 15% waste factor.
     *
     * For a rectangular furniture piece:
     *   - Front + Back  = 2 × (W × H)
     *   - Left + Right  = 2 × (D × H)
     *   - Top + Bottom  = 2 × (W × D)
     */
    fun calculateSurfaceArea(widthFt: Double, heightFt: Double, depthFt: Double): Double {
        val frontBack = 2 * widthFt * heightFt
        val sides     = 2 * depthFt * heightFt
        val topBottom = 2 * widthFt * depthFt
        val rawArea   = frontBack + sides + topBottom
        val withWaste = rawArea * 1.15   // 15% waste factor
        return (withWaste * 100).roundToInt() / 100.0
    }

    /**
     * Calculates total material cost.
     * @param sqFt       total square feet of wood
     * @param costPerSqFt cost per sq ft in INR
     * @param laborCost  flat labor cost in INR
     */
    fun calculateTotalCost(sqFt: Double, costPerSqFt: Double, laborCost: Double): Double {
        val materialCost = sqFt * costPerSqFt
        return (materialCost + laborCost)
    }

    /**
     * Returns a human-readable breakdown string.
     */
    fun getBreakdown(
        widthFt: Double,
        heightFt: Double,
        depthFt: Double,
        woodType: String,
        costPerSqFt: Double,
        laborCost: Double
    ): String {
        val sqFt         = calculateSurfaceArea(widthFt, heightFt, depthFt)
        val materialCost = sqFt * costPerSqFt
        val total        = materialCost + laborCost

        return buildString {
            appendLine("📐 Dimensions: ${widthFt}W × ${heightFt}H × ${depthFt}D ft")
            appendLine("🪵 Wood Type: $woodType")
            appendLine("📊 Surface Area: $sqFt sq ft (incl. 15% waste)")
            appendLine("💰 Material Cost: ₹${"%.2f".format(materialCost)}")
            appendLine("🔨 Labour Cost: ₹${"%.2f".format(laborCost)}")
            appendLine("─────────────────────────")
            append("✅ Total Estimate: ₹${"%.2f".format(total)}")
        }
    }
}
