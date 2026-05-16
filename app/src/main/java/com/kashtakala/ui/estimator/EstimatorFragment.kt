package com.kashtakala.ui.estimator

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.fragment.app.activityViewModels
import com.kashtakala.data.CatalogData
import com.kashtakala.data.model.PriceQuote
import com.kashtakala.databinding.FragmentEstimatorBinding
import com.kashtakala.ui.quote.QuoteViewModel
import com.kashtakala.utils.toast

class EstimatorFragment : Fragment() {

    private var _binding: FragmentEstimatorBinding? = null
    private val binding get() = _binding!!

    private val viewModel: EstimatorViewModel by viewModels()
    private val quoteViewModel: QuoteViewModel by activityViewModels()

    companion object {
        const val ARG_DESIGN_ID = "arg_design_id"
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEstimatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupWoodTypeSpinner()
        setupCalculateButton()
        setupSaveButton()
        observeResults()

        // Pre-fill if coming from design detail
        val designId = activity?.intent?.getIntExtra(ARG_DESIGN_ID, -1) ?: -1
        if (designId != -1) {
            val design = CatalogData.designs.find { it.id == designId }
            design?.let {
                binding.etWidth.setText(it.baseWidthFt.toString())
                binding.etHeight.setText(it.baseHeightFt.toString())
                binding.etDepth.setText(it.baseDepthFt.toString())
                binding.etDesignName.setText(it.name)
            }
        }
    }

    private fun setupWoodTypeSpinner() {
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            CatalogData.woodTypes
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerWoodType.adapter = adapter
    }

    private fun setupCalculateButton() {
        binding.btnCalculate.setOnClickListener {
            viewModel.calculate(
                widthStr  = binding.etWidth.text.toString(),
                heightStr = binding.etHeight.text.toString(),
                depthStr  = binding.etDepth.text.toString(),
                woodType  = binding.spinnerWoodType.selectedItem.toString(),
                laborStr  = binding.etLaborCost.text.toString()
            )
        }
    }

    private fun setupSaveButton() {
        binding.btnSaveQuote.setOnClickListener {
            val result = viewModel.result.value ?: run {
                requireContext().toast("Please calculate first")
                return@setOnClickListener
            }
            val customerName = binding.etCustomerName.text.toString().trim()
            val designName   = binding.etDesignName.text.toString().trim()

            if (customerName.isEmpty()) {
                binding.etCustomerName.error = "Enter customer name"
                return@setOnClickListener
            }

            val quote = PriceQuote(
                designName    = designName.ifEmpty { "Custom Design" },
                customerName  = customerName,
                widthFt       = result.widthFt,
                heightFt      = result.heightFt,
                depthFt       = result.depthFt,
                woodType      = result.woodType,
                woodCostPerSqFt = result.costPerSqFt,
                laborCost     = result.laborCost,
                totalSqFt     = result.totalSqFt,
                totalCost     = result.totalCost
            )
            quoteViewModel.insert(quote)
            requireContext().toast("Quote saved successfully!")
            clearForm()
        }
    }

    private fun observeResults() {
        viewModel.result.observe(viewLifecycleOwner) { result ->
            if (result != null) {
                binding.cardResult.visibility = View.VISIBLE
                binding.tvBreakdown.text      = result.breakdown
                binding.tvTotalCost.text      = "Total: ₹${"%.2f".format(result.totalCost)}"
            } else {
                binding.cardResult.visibility = View.GONE
            }
        }

        viewModel.error.observe(viewLifecycleOwner) { error ->
            if (error != null) {
                requireContext().toast(error)
                viewModel.clearError()
            }
        }
    }

    private fun clearForm() {
        binding.etWidth.text?.clear()
        binding.etHeight.text?.clear()
        binding.etDepth.text?.clear()
        binding.etLaborCost.text?.clear()
        binding.etCustomerName.text?.clear()
        binding.etDesignName.text?.clear()
        viewModel.clearResult()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
