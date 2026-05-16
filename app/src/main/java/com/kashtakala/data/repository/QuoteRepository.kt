package com.kashtakala.data.repository

import androidx.lifecycle.LiveData
import com.kashtakala.data.dao.PriceQuoteDao
import com.kashtakala.data.model.PriceQuote

class QuoteRepository(private val dao: PriceQuoteDao) {

    val allQuotes: LiveData<List<PriceQuote>> = dao.getAllQuotes()

    suspend fun insert(quote: PriceQuote): Long = dao.insert(quote)

    suspend fun update(quote: PriceQuote) = dao.update(quote)

    suspend fun delete(quote: PriceQuote) = dao.delete(quote)

    suspend fun getById(id: Int): PriceQuote? = dao.getQuoteById(id)
}
