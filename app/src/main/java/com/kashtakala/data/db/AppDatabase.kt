package com.kashtakala.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.kashtakala.data.dao.PortfolioDao
import com.kashtakala.data.dao.PriceQuoteDao
import com.kashtakala.data.model.PortfolioItem
import com.kashtakala.data.model.PriceQuote

@Database(
    entities = [PriceQuote::class, PortfolioItem::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun priceQuoteDao(): PriceQuoteDao
    abstract fun portfolioDao(): PortfolioDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "kashta_kala_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
