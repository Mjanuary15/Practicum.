package com.example.campsitecommander

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class DetailedListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detailed_list)

        val container = findViewById<LinearLayout>(R.id.llDetailedContainer)
        val btnBackToBase = findViewById<Button>(R.id.btnBackToBase)

        btnBackToBase.setOnClickListener {
            finish()
        }

        // Using a loop to iterate through parallel arrays and display detailed information
        for (i in 0 until DataManager.itemCount) {
            val itemName = DataManager.itemNames[i]
            val itemCategory = DataManager.itemCategories[i]
            val itemQuantity = DataManager.itemQuantities[i]
            val itemNotes = DataManager.itemNotes[i]

            val itemLayout = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(16, 16, 16, 16)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    setMargins(0, 0, 0, 16)
                }
                background = ContextCompat.getDrawable(context, android.R.drawable.dialog_holo_light_frame)
            }

            val tvName = TextView(this).apply {
                text = itemName
                textSize = 20f
                setTextColor(ContextCompat.getColor(context, R.color.forest_green_dark))
                setTypeface(null, android.graphics.Typeface.BOLD)
            }

            val tvDetails = TextView(this).apply {
                text = "Category: $itemCategory | Qty: $itemQuantity"
                textSize = 16f
                setTextColor(ContextCompat.getColor(context, R.color.forest_green))
            }

            val tvNotes = TextView(this).apply {
                text = if (itemNotes.isNullOrEmpty()) "No notes" else "Notes: $itemNotes"
                textSize = 14f
                setTextColor(ContextCompat.getColor(context, R.color.earth_brown))
                setPadding(0, 8, 0, 0)
            }

            itemLayout.addView(tvName)
            itemLayout.addView(tvDetails)
            itemLayout.addView(tvNotes)

            container.addView(itemLayout)
        }
    }
}