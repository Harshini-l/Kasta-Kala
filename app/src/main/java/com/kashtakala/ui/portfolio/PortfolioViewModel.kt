package com.kashtakala.ui.portfolio

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.kashtakala.data.db.AppDatabase
import com.kashtakala.data.model.PortfolioItem
import com.kashtakala.data.repository.PortfolioRepository
import kotlinx.coroutines.launch

class PortfolioViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: PortfolioRepository
    val allItems: LiveData<List<PortfolioItem>>

    init {
        val dao = AppDatabase.getDatabase(application).portfolioDao()
        repository = PortfolioRepository(dao)
        allItems   = repository.allItems
    }

    fun insert(item: PortfolioItem) = viewModelScope.launch {
        repository.insert(item)
    }

    fun delete(item: PortfolioItem) = viewModelScope.launch {
        repository.delete(item)
    }

    fun update(item: PortfolioItem) = viewModelScope.launch {
        repository.update(item)
    }
}
