package com.kashtakala.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.kashtakala.data.model.PriceQuote

@Dao
interface PriceQuoteDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(quote: PriceQuote): Long
    
    @Update
    suspend fun update(quote: PriceQuote)
    
    @Delete
    suspend fun delete(quote: PriceQuote)
    
    @Query("SELECT * FROM price_quotes ORDER BY createdAt DESC")
    fun getAllQuotes(): LiveData<List<PriceQuote>>
    
    @Query("SELECT * FROM price_quotes WHERE id = :quoteId")
    suspend fun getQuoteById(quoteId: Int): PriceQuote?
    
    @Query("DELETE FROM price_quotes")
    suspend fun deleteAll()
}
