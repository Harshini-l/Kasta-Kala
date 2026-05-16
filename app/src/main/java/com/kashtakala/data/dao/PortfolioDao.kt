package com.kashtakala.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.kashtakala.data.model.PortfolioItem

@Dao
interface PortfolioDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: PortfolioItem): Long
    
    @Update
    suspend fun update(item: PortfolioItem)
    
    @Delete
    suspend fun delete(item: PortfolioItem)
    
    @Query("SELECT * FROM portfolio_items ORDER BY createdAt DESC")
    fun getAllItems(): LiveData<List<PortfolioItem>>
    
    @Query("SELECT * FROM portfolio_items WHERE id = :itemId")
    suspend fun getItemById(itemId: Int): PortfolioItem?
    
    @Query("DELETE FROM portfolio_items")
    suspend fun deleteAll()
}
