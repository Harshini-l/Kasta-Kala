package com.kashtakala.ui.quote

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.kashtakala.databinding.ActivityQuoteDetailBinding
import com.kashtakala.utils.toFormattedDate
import com.kashtakala.utils.toRupees

class QuoteDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityQuoteDetailBinding

    companion object {
        const val EXTRA_QUOTE_ID         = "extra_quote_id"
        const val EXTRA_DESIGN_NAME      = "extra_design_name"
        const val EXTRA_CUSTOMER_NAME    = "extra_customer_name"
        const val EXTRA_WOOD_TYPE        = "extra_wood_type"
        const val EXTRA_WIDTH            = "extra_width"
        const val EXTRA_HEIGHT           = "extra_height"
        const val EXTRA_DEPTH            = "extra_depth"
        const val EXTRA_TOTAL_SQFT       = "extra_total_sqft"
        const val EXTRA_WOOD_COST        = "extra_wood_cost"
        const val EXTRA_LABOR_COST       = "extra_labor_cost"
        const val EXTRA_TOTAL_COST       = "extra_total_cost"
        const val EXTRA_CREATED_AT       = "extra_created_at"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQuoteDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Quote Details"

        val designName   = intent.getStringExtra(EXTRA_DESIGN_NAME)   ?: "—"
        val customerName = intent.getStringExtra(EXTRA_CUSTOMER_NAME) ?: "—"
        val woodType     = intent.getStringExtra(EXTRA_WOOD_TYPE)      ?: "—"
        val width        = intent.getDoubleExtra(EXTRA_WIDTH, 0.0)
        val height       = intent.getDoubleExtra(EXTRA_HEIGHT, 0.0)
        val depth        = intent.getDoubleExtra(EXTRA_DEPTH, 0.0)
        val totalSqFt    = intent.getDoubleExtra(EXTRA_TOTAL_SQFT, 0.0)
        val woodCost     = intent.getDoubleExtra(EXTRA_WOOD_COST, 0.0)
        val laborCost    = intent.getDoubleExtra(EXTRA_LABOR_COST, 0.0)
        val totalCost    = intent.getDoubleExtra(EXTRA_TOTAL_COST, 0.0)
        val createdAt    = intent.getLongExtra(EXTRA_CREATED_AT, 0L)

        binding.tvQdDesignName.text    = designName
        binding.tvQdCustomerName.text  = "Customer: $customerName"
        binding.tvQdWoodType.text      = "Wood Type: $woodType"
        binding.tvQdDimensions.text    = "Dimensions: ${width}W × ${height}H × ${depth}D ft"
        binding.tvQdSurfaceArea.text   = "Surface Area: ${"%.2f".format(totalSqFt)} sq ft"
        binding.tvQdWoodCost.text      = "Wood Cost (₹${woodCost}/sq ft): ${(totalSqFt * woodCost).toRupees()}"
        binding.tvQdLaborCost.text     = "Labour Cost: ${laborCost.toRupees()}"
        binding.tvQdTotalCost.text     = totalCost.toRupees()
        binding.tvQdDate.text          = "Generated on: ${createdAt.toFormattedDate()}"
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
