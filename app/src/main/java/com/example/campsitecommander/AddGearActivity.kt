package com.example.campsitecommander

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddGearActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_gear)

        val etItemName = findViewById<EditText>(R.id.etItemName)
        val autoCompleteCategory = findViewById<AutoCompleteTextView>(R.id.autoCompleteCategory)
        val etQuantity = findViewById<EditText>(R.id.etQuantity)
        val etNotes = findViewById<EditText>(R.id.etNotes)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnBackToBase = findViewById<Button>(R.id.btnBackToBase)

        // Setup categories for the modern dropdown
        val categories = arrayOf("Shelter", "Cooking", "First Aid", "Clothing", "Food", "Other")
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, categories)
        autoCompleteCategory.setAdapter(adapter)

        btnSave.setOnClickListener {
            val name = etItemName.text.toString().trim()
            val category = autoCompleteCategory.text.toString().trim()
            val quantityStr = etQuantity.text.toString().trim()
            val notes = etNotes.text.toString().trim()

            if (name.isNotEmpty() && category.isNotEmpty() && quantityStr.isNotEmpty()) {
                val quantity = quantityStr.toIntOrNull() ?: 1
                DataManager.addItem(name, category, quantity, notes)
                Toast.makeText(this, "$name added to $category", Toast.LENGTH_SHORT).show()
                finish() // Go back to MainActivity
            } else {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            }
        }

        btnBackToBase.setOnClickListener {
            finish()
        }
    }
}