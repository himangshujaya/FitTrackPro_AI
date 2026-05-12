package com.example.fittrackpro.data

class FoodRepository(private val dao: FoodDao) {
    fun getEntriesForDate(date: String) = dao.getEntriesForDate(date)
    suspend fun addEntry(entry: FoodEntry) = dao.insert(entry)
    suspend fun deleteEntry(entry: FoodEntry) = dao.delete(entry)
}
