package com.example.mobile_assignment1

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    private lateinit var input1: EditText
    private lateinit var input2: EditText
    private lateinit var input3: EditText
    private lateinit var Add: Button
    private lateinit var filter: Button
    private lateinit var showAll: Button
    private lateinit var RecList: ListView
    private lateinit var spinner: Spinner
    private lateinit var db: AppDB
    private var recipesList: List<recipes> = listOf()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
         input1 = findViewById(R.id.input1);
         input2 = findViewById(R.id.input2);
         input3 = findViewById(R.id.input3);
         Add = findViewById(R.id.btn1)
         filter = findViewById(R.id.Fliter)
         showAll = findViewById(R.id.show)
         RecList = findViewById(R.id.rec)
         spinner = findViewById(R.id.spinner)

        db = AppDB.getDB(this)


        Add.setOnClickListener {addRecipe()}
        filter.setOnClickListener { filterRecipes() }
        showAll.setOnClickListener { loadRecipes() }


        RecList.setOnItemClickListener { _, _, position, _ ->
            val selected = recipesList[position]
            val intent = Intent(this, RecipeDetailsActivity::class.java)
            intent.putExtra("title", selected.title)
            intent.putExtra("category", selected.category)
            intent.putExtra("ingredients", selected.ingredients)

            startActivity(intent)
        }

        loadRecipes()
        loadCategories()
    }

    private fun addRecipe() {
        val title = input1.text.toString()
        val ingredients = input2.text.toString()
        val category = input3.text.toString()

        if (title.isBlank() || ingredients.isBlank() || category.isBlank()) {
            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val newRecipe = recipes(title = title, ingredients = ingredients, category = category)

        lifecycleScope.launch {
            db.dao().insert(newRecipe)
            withContext(Dispatchers.Main) {
                Toast.makeText(this@MainActivity, "Recipe Added", Toast.LENGTH_SHORT).show()
                input1.text.clear()
                input2.text.clear()
                input3.text.clear()
                loadRecipes()
                loadCategories()
            }
        }
    }

    private fun loadRecipes() {
        lifecycleScope.launch {
            recipesList = db.dao().getAll()
            val adapter = ArrayAdapter(
                this@MainActivity,
                android.R.layout.simple_list_item_2,
                android.R.id.text1,
                recipesList.map { "${it.title} (${it.category})" }
            )
            withContext(Dispatchers.Main) {
                RecList.adapter = adapter
            }
        }
    }

    private fun loadCategories() {
        lifecycleScope.launch {
            val categories = db.dao().getCategories()
            withContext(Dispatchers.Main) {
                val adapter = ArrayAdapter(
                    this@MainActivity,
                    android.R.layout.simple_spinner_item,
                    categories
                )
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                spinner.adapter = adapter
            }
        }
    }

    private fun filterRecipes() {
        val selectedCategory = spinner.selectedItem ?: return
        lifecycleScope.launch {
            recipesList = db.dao().getByCategory(selectedCategory.toString())
            val adapter = ArrayAdapter(
                this@MainActivity,
                android.R.layout.simple_list_item_2,
                android.R.id.text1,
                recipesList.map { "${it.title} (${it.category})" }
            )
            withContext(Dispatchers.Main) {
                RecList.adapter = adapter
            }
        }


    }

}
