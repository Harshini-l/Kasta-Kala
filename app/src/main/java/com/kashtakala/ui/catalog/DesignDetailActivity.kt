package com.kashtakala.ui.catalog

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.kashtakala.R
import com.kashtakala.data.CatalogData
import com.kashtakala.data.model.DesignItem
import com.kashtakala.databinding.ActivityDesignDetailBinding
import com.kashtakala.ui.estimator.EstimatorFragment

class DesignDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDesignDetailBinding

    companion object {
        const val EXTRA_DESIGN_ID = "extra_design_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDesignDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val designId = intent.getIntExtra(EXTRA_DESIGN_ID, -1)
        val design   = CatalogData.designs.find { it.id == designId }

        design?.let { bindDesign(it) } ?: finish()
    }

    private fun bindDesign(design: DesignItem) {
        supportActionBar?.title = design.name

        Glide.with(this)
            .load(design.imageResId)
            .placeholder(R.drawable.ic_furniture_placeholder)
            .into(binding.ivDetailImage)

        binding.tvDetailName.text        = design.name
        binding.tvDetailCategory.text    = design.category
        binding.tvDetailDescription.text = design.description
        binding.tvDetailDimensions.text  =
            "Default Size: ${design.baseWidthFt}W × ${design.baseHeightFt}H × ${design.baseDepthFt}D ft"
        binding.tvDetailWoodTypes.text   = "Available Wood: ${design.woodTypes.joinToString(", ")}"

        binding.btnFavoriteDetail.setImageResource(
            if (design.isFavorite) R.drawable.ic_favorite_filled
            else R.drawable.ic_favorite_outline
        )
        binding.btnFavoriteDetail.setOnClickListener {
            design.isFavorite = !design.isFavorite
            binding.btnFavoriteDetail.setImageResource(
                if (design.isFavorite) R.drawable.ic_favorite_filled
                else R.drawable.ic_favorite_outline
            )
        }

        binding.btnEstimateThis.setOnClickListener {
            // Navigate to MainActivity and pass design id so Estimator can pre-fill
            val intent = Intent(this, com.kashtakala.ui.main.MainActivity::class.java).apply {
                putExtra(com.kashtakala.ui.estimator.EstimatorFragment.ARG_DESIGN_ID, design.id)
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            }
            startActivity(intent)
            finish()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
