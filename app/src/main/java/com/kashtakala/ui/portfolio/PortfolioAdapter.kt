package com.kashtakala.ui.portfolio

import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.kashtakala.R
import com.kashtakala.data.model.PortfolioItem
import com.kashtakala.databinding.ItemPortfolioCardBinding
import com.kashtakala.utils.toFormattedDate

class PortfolioAdapter(
    private val onDeleteClick: (PortfolioItem) -> Unit
) : ListAdapter<PortfolioItem, PortfolioAdapter.PortfolioViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PortfolioViewHolder {
        val binding = ItemPortfolioCardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PortfolioViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PortfolioViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class PortfolioViewHolder(
        private val binding: ItemPortfolioCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: PortfolioItem) {
            binding.tvPortfolioTitle.text = item.title
            binding.tvPortfolioDesc.text  = item.description
            binding.tvPortfolioDate.text  = item.createdAt.toFormattedDate()

            Glide.with(binding.root.context)
                .load(Uri.parse(item.imagePath))
                .placeholder(R.drawable.ic_furniture_placeholder)
                .centerCrop()
                .into(binding.ivPortfolioImage)

            binding.btnDeletePortfolio.setOnClickListener { onDeleteClick(item) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<PortfolioItem>() {
        override fun areItemsTheSame(old: PortfolioItem, new: PortfolioItem) = old.id == new.id
        override fun areContentsTheSame(old: PortfolioItem, new: PortfolioItem) = old == new
    }
}
