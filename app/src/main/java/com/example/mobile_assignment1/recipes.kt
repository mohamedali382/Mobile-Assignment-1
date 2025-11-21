package com.example.mobile_assignment1
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class recipes(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val ingredients: String,
    val category: String
)