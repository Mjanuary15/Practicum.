package com.example.campsitecommander

import android.os.Bundle
import android.view.Gravity
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class ChecklistActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checklist)

        val container = findViewById<LinearLayout>(R.id.llChecklistContainer)

        // Using a loop to iterate through parallel arrays and display items
        for (i in 0 until DataManager.itemCount) {
            val itemName = DataManager.itemNames[i]
            val itemCategory = DataManager.itemCategories[i]
            val isPacked = DataManager.itemPackedStatus[i]

            // Create a horizontal layout for each item row
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    setMargins(0, 8, 0, 8)
                }
                setPadding(16, 16, 16, 16)
                gravity = Gravity.CENTER_VERTICAL
                background = ContextCompat.getDrawable(context, android.R.drawable.dialog_holo_light_frame)
            }

            // Checkbox for packed status
            val checkBox = CheckBox(this).apply {
                isChecked = isPacked
                setOnCheckedChangeListener { _, isChecked ->
                    DataManager.itemPackedStatus[i] = isChecked
                }
            }

            // Info text (Name and Category)
            val infoLayout = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
                setPadding(16, 0, 0, 0)
            }

            val tvName = TextView(this).apply {
                text = itemName
                textSize = 18f
                setTextColor(ContextCompat.getColor(context, R.color.forest_green_dark))
                setTypeface(null, android.graphics.Typeface.BOLD)
            }

            val tvCategory = TextView(this).apply {
                text = "Category: $itemCategory"
                textSize = 14f
                setTextColor(ContextCompat.getColor(context, R.color.earth_brown))
            }

            infoLayout.addView(tvName)
            infoLayout.addView(tvCategory)

            row.addView(checkBox)
            row.addView(infoLayout)

            container.addView(row)
        }
    }
}