package com.example.mobile_assignment1

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface recipesDao {

    @Insert
    fun insert(recipe: recipes)

    @Query("SELECT * FROM recipes")
    fun getAll(): List<recipes>

    @Query("SELECT DISTINCT category FROM recipes")
    fun getCategories(): List<String>

    @Query("SELECT * FROM recipes WHERE category = :c")
    fun getByCategory(c: String): List<recipes>

    @Query("SELECT * FROM recipes WHERE id = :id")
    fun getById(id: Int): recipes
}