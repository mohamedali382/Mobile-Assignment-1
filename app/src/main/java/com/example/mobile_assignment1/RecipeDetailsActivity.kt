package com.example.mobile_assignment1

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RecipeDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recipe_details)

        val title = intent.getStringExtra("title")
        val category = intent.getStringExtra("category")
        val ingredients = intent.getStringExtra("ingredients")


        findViewById<TextView>(R.id.RecTitile).text = title
        findViewById<TextView>(R.id.Ing).text = ingredients
        findViewById<TextView>(R.id.Category).text = category

    }
}
