package com.kashtakala.ui.portfolio

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.textfield.TextInputEditText
import com.kashtakala.R
import com.kashtakala.data.model.PortfolioItem
import com.kashtakala.databinding.FragmentPortfolioBinding
import com.kashtakala.utils.toast

class PortfolioFragment : Fragment() {

    private var _binding: FragmentPortfolioBinding? = null
    private val binding get() = _binding!!

    private val viewModel: PortfolioViewModel by viewModels()
    private lateinit var adapter: PortfolioAdapter
    private var selectedImageUri: Uri? = null

    private val imagePickerLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            selectedImageUri = it
            showAddDialog(it)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPortfolioBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeItems()

        binding.fabAddPortfolio.setOnClickListener {
            imagePickerLauncher.launch("image/*")
        }
    }

    private fun setupRecyclerView() {
        adapter = PortfolioAdapter(
            onDeleteClick = { item -> confirmDelete(item) }
        )
        binding.recyclerPortfolio.layoutManager =
            androidx.recyclerview.widget.GridLayoutManager(requireContext(), 2)
        binding.recyclerPortfolio.adapter = adapter
    }

    private fun observeItems() {
        viewModel.allItems.observe(viewLifecycleOwner) { items ->
            adapter.submitList(items)
            binding.tvEmptyPortfolio.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun showAddDialog(imageUri: Uri) {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_portfolio, null)
        val etTitle       = dialogView.findViewById<TextInputEditText>(R.id.etPortfolioTitle)
        val etDescription = dialogView.findViewById<TextInputEditText>(R.id.etPortfolioDescription)

        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Add to Portfolio")
            .setView(dialogView)
            .setPositiveButton("Add") { _, _ ->
                val title = etTitle.text.toString().trim()
                val desc  = etDescription.text.toString().trim()
                if (title.isEmpty()) {
                    requireContext().toast("Please enter a title")
                    return@setPositiveButton
                }
                val item = PortfolioItem(
                    title       = title,
                    description = desc,
                    imagePath   = imageUri.toString()
                )
                viewModel.insert(item)
                requireContext().toast("Added to portfolio!")
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun confirmDelete(item: PortfolioItem) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Remove Item")
            .setMessage("Remove \"${item.title}\" from portfolio?")
            .setPositiveButton("Remove") { _, _ ->
                viewModel.delete(item)
                requireContext().toast("Removed from portfolio")
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
