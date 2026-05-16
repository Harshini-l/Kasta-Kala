package com.kashtakala.data.repository

import androidx.lifecycle.LiveData
import com.kashtakala.data.dao.PortfolioDao
import com.kashtakala.data.model.PortfolioItem

class PortfolioRepository(private val dao: PortfolioDao) {

    val allItems: LiveData<List<PortfolioItem>> = dao.getAllItems()

    suspend fun insert(item: PortfolioItem): Long = dao.insert(item)

    suspend fun update(item: PortfolioItem) = dao.update(item)

    suspend fun delete(item: PortfolioItem) = dao.delete(item)

    suspend fun getById(id: Int): PortfolioItem? = dao.getItemById(id)
}
