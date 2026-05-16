package com.kashtakala.ui.catalog

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.google.android.material.chip.Chip
import com.kashtakala.data.CatalogData
import com.kashtakala.data.model.DesignItem
import com.kashtakala.databinding.FragmentCatalogBinding

class CatalogFragment : Fragment() {

    private var _binding: FragmentCatalogBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CatalogViewModel by viewModels()
    private lateinit var adapter: DesignAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCatalogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupCategoryChips()
        setupSearch()
        observeDesigns()
    }

    private fun setupRecyclerView() {
        adapter = DesignAdapter(
            onItemClick   = { design -> openDetail(design) },
            onFavoriteClick = { design -> viewModel.toggleFavorite(design.id) }
        )
        binding.recyclerDesigns.layoutManager =
            androidx.recyclerview.widget.GridLayoutManager(requireContext(), 2)
        binding.recyclerDesigns.adapter = adapter
    }

    private fun setupCategoryChips() {
        CatalogData.categories.forEach { category ->
            val chip = Chip(requireContext()).apply {
                text = category
                isCheckable = true
                isChecked = category == "All"
                setOnClickListener { viewModel.setCategory(category) }
            }
            binding.chipGroupCategories.addView(chip)
        }
    }

    private fun setupSearch() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?) = false
            override fun onQueryTextChange(newText: String?): Boolean {
                viewModel.setSearchQuery(newText ?: "")
                return true
            }
        })
    }

    private fun observeDesigns() {
        viewModel.designs.observe(viewLifecycleOwner) { designs ->
            adapter.submitList(designs.toMutableList())
            binding.tvEmpty.visibility = if (designs.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun openDetail(design: DesignItem) {
        val intent = Intent(requireContext(), DesignDetailActivity::class.java).apply {
            putExtra(DesignDetailActivity.EXTRA_DESIGN_ID, design.id)
        }
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
