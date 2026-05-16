package com.kashtakala.ui.estimator

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.kashtakala.data.CatalogData
import com.kashtakala.utils.MaterialEstimator

class EstimatorViewModel : ViewModel() {

    private val _result = MutableLiveData<EstimatorResult?>()
    val result: LiveData<EstimatorResult?> = _result

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun calculate(
        widthStr: String,
        heightStr: String,
        depthStr: String,
        woodType: String,
        laborStr: String
    ) {
        val width  = widthStr.toDoubleOrNull()
        val height = heightStr.toDoubleOrNull()
        val depth  = depthStr.toDoubleOrNull()
        val labor  = laborStr.toDoubleOrNull() ?: 0.0

        if (width == null || height == null || depth == null) {
            _error.value = "Please enter valid dimensions"
            return
        }
        if (width <= 0 || height <= 0 || depth <= 0) {
            _error.value = "Dimensions must be greater than 0"
            return
        }

        val costPerSqFt = CatalogData.woodCostMap[woodType] ?: 60.0
        val sqFt        = MaterialEstimator.calculateSurfaceArea(width, height, depth)
        val total       = MaterialEstimator.calculateTotalCost(sqFt, costPerSqFt, labor)
        val breakdown   = MaterialEstimator.getBreakdown(width, height, depth, woodType, costPerSqFt, labor)

        _error.value = null
        _result.value = EstimatorResult(
            widthFt       = width,
            heightFt      = height,
            depthFt       = depth,
            woodType      = woodType,
            costPerSqFt   = costPerSqFt,
            laborCost     = labor,
            totalSqFt     = sqFt,
            totalCost     = total,
            breakdown     = breakdown
        )
    }

    fun clearResult() { _result.value = null }
    fun clearError()  { _error.value  = null }
}

data class EstimatorResult(
    val widthFt: Double,
    val heightFt: Double,
    val depthFt: Double,
    val woodType: String,
    val costPerSqFt: Double,
    val laborCost: Double,
    val totalSqFt: Double,
    val totalCost: Double,
    val breakdown: String
)
