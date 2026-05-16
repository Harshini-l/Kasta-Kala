package com.kashtakala.ui.quote

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.kashtakala.data.db.AppDatabase
import com.kashtakala.data.model.PriceQuote
import com.kashtakala.data.repository.QuoteRepository
import kotlinx.coroutines.launch

class QuoteViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: QuoteRepository
    val allQuotes: LiveData<List<PriceQuote>>

    init {
        val dao = AppDatabase.getDatabase(application).priceQuoteDao()
        repository = QuoteRepository(dao)
        allQuotes  = repository.allQuotes
    }

    fun insert(quote: PriceQuote) = viewModelScope.launch {
        repository.insert(quote)
    }

    fun delete(quote: PriceQuote) = viewModelScope.launch {
        repository.delete(quote)
    }
}
