package com.kashtakala.ui.quote

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.kashtakala.data.model.PriceQuote
import com.kashtakala.databinding.FragmentQuoteBinding
import com.kashtakala.utils.toast

class QuoteFragment : Fragment() {

    private var _binding: FragmentQuoteBinding? = null
    private val binding get() = _binding!!

    private val viewModel: QuoteViewModel by activityViewModels()
    private lateinit var adapter: QuoteAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentQuoteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeQuotes()
    }

    private fun setupRecyclerView() {
        adapter = QuoteAdapter(
            onDeleteClick = { quote -> confirmDelete(quote) }
        )
        binding.recyclerQuotes.layoutManager =
            androidx.recyclerview.widget.LinearLayoutManager(requireContext())
        binding.recyclerQuotes.adapter = adapter
    }

    private fun observeQuotes() {
        viewModel.allQuotes.observe(viewLifecycleOwner) { quotes ->
            adapter.submitList(quotes)
            binding.tvEmptyQuotes.visibility = if (quotes.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun confirmDelete(quote: PriceQuote) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Delete Quote")
            .setMessage("Delete quote for ${quote.customerName}?")
            .setPositiveButton("Delete") { _, _ ->
                viewModel.delete(quote)
                requireContext().toast("Quote deleted")
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
