package com.kashtakala.ui.quote

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.kashtakala.data.model.PriceQuote
import com.kashtakala.databinding.ItemQuoteCardBinding
import com.kashtakala.utils.toFormattedDate
import com.kashtakala.utils.toRupees

class QuoteAdapter(
    private val onDeleteClick: (PriceQuote) -> Unit
) : ListAdapter<PriceQuote, QuoteAdapter.QuoteViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QuoteViewHolder {
        val binding = ItemQuoteCardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return QuoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: QuoteViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class QuoteViewHolder(
        private val binding: ItemQuoteCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(quote: PriceQuote) {
            binding.tvQuoteDesign.text   = quote.designName
            binding.tvQuoteCustomer.text = "Customer: ${quote.customerName}"
            binding.tvQuoteWood.text     = "Wood: ${quote.woodType}"
            binding.tvQuoteSqFt.text     = "Area: ${"%.2f".format(quote.totalSqFt)} sq ft"
            binding.tvQuoteTotal.text    = "Total: ${quote.totalCost.toRupees()}"
            binding.tvQuoteDate.text     = quote.createdAt.toFormattedDate()

            binding.btnDeleteQuote.setOnClickListener { onDeleteClick(quote) }

            binding.root.setOnClickListener {
                val context = binding.root.context
                val intent  = Intent(context, QuoteDetailActivity::class.java).apply {
                    putExtra(QuoteDetailActivity.EXTRA_DESIGN_NAME,   quote.designName)
                    putExtra(QuoteDetailActivity.EXTRA_CUSTOMER_NAME, quote.customerName)
                    putExtra(QuoteDetailActivity.EXTRA_WOOD_TYPE,     quote.woodType)
                    putExtra(QuoteDetailActivity.EXTRA_WIDTH,         quote.widthFt)
                    putExtra(QuoteDetailActivity.EXTRA_HEIGHT,        quote.heightFt)
                    putExtra(QuoteDetailActivity.EXTRA_DEPTH,         quote.depthFt)
                    putExtra(QuoteDetailActivity.EXTRA_TOTAL_SQFT,    quote.totalSqFt)
                    putExtra(QuoteDetailActivity.EXTRA_WOOD_COST,     quote.woodCostPerSqFt)
                    putExtra(QuoteDetailActivity.EXTRA_LABOR_COST,    quote.laborCost)
                    putExtra(QuoteDetailActivity.EXTRA_TOTAL_COST,    quote.totalCost)
                    putExtra(QuoteDetailActivity.EXTRA_CREATED_AT,    quote.createdAt)
                }
                context.startActivity(intent)
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<PriceQuote>() {
        override fun areItemsTheSame(old: PriceQuote, new: PriceQuote) = old.id == new.id
        override fun areContentsTheSame(old: PriceQuote, new: PriceQuote) = old == new
    }
}
