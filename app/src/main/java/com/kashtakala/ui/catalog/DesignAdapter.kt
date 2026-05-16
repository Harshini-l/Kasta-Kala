package com.kashtakala.ui.catalog

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.kashtakala.R
import com.kashtakala.data.model.DesignItem
import com.kashtakala.databinding.ItemDesignCardBinding

class DesignAdapter(
    private val onItemClick: (DesignItem) -> Unit,
    private val onFavoriteClick: (DesignItem) -> Unit
) : ListAdapter<DesignItem, DesignAdapter.DesignViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DesignViewHolder {
        val binding = ItemDesignCardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return DesignViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DesignViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class DesignViewHolder(
        private val binding: ItemDesignCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(design: DesignItem) {
            binding.tvDesignName.text     = design.name
            binding.tvDesignCategory.text = design.category

            Glide.with(binding.root.context)
                .load(design.imageResId)
                .placeholder(R.drawable.ic_furniture_placeholder)
                .centerCrop()
                .into(binding.ivDesignImage)

            binding.btnFavorite.setImageResource(
                if (design.isFavorite) R.drawable.ic_favorite_filled
                else R.drawable.ic_favorite_outline
            )

            binding.root.setOnClickListener { onItemClick(design) }
            binding.btnFavorite.setOnClickListener {
                onFavoriteClick(design)
                // Toggle icon immediately for responsiveness
                design.isFavorite = !design.isFavorite
                binding.btnFavorite.setImageResource(
                    if (design.isFavorite) R.drawable.ic_favorite_filled
                    else R.drawable.ic_favorite_outline
                )
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<DesignItem>() {
        override fun areItemsTheSame(old: DesignItem, new: DesignItem) = old.id == new.id
        override fun areContentsTheSame(old: DesignItem, new: DesignItem) = old == new
    }
}
