package com.kashtakala.ui.catalog

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.kashtakala.data.CatalogData
import com.kashtakala.data.model.DesignItem

class CatalogViewModel : ViewModel() {

    private val _designs = MutableLiveData<List<DesignItem>>()
    val designs: LiveData<List<DesignItem>> = _designs

    private val _selectedCategory = MutableLiveData("All")
    val selectedCategory: LiveData<String> = _selectedCategory

    private val _searchQuery = MutableLiveData("")

    init {
        loadDesigns()
    }

    private fun loadDesigns() {
        applyFilters()
    }

    fun setCategory(category: String) {
        _selectedCategory.value = category
        applyFilters()
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
        applyFilters()
    }

    fun toggleFavorite(designId: Int) {
        val item = CatalogData.designs.find { it.id == designId }
        item?.isFavorite = !(item?.isFavorite ?: false)
        applyFilters()
    }

    fun getFavorites(): List<DesignItem> =
        CatalogData.designs.filter { it.isFavorite }

    private fun applyFilters() {
        val category = _selectedCategory.value ?: "All"
        val query    = _searchQuery.value?.lowercase() ?: ""

        val filtered = CatalogData.designs.filter { design ->
            val matchesCategory = category == "All" || design.category == category
            val matchesQuery    = query.isEmpty() ||
                    design.name.lowercase().contains(query) ||
                    design.category.lowercase().contains(query)
            matchesCategory && matchesQuery
        }
        _designs.value = filtered
    }
}
