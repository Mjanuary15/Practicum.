package com.example.campsitecommander

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvTotalItems: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvTotalItems = findViewById(R.id.tvTotalItems)
        val btnAddGear = findViewById<Button>(R.id.btnAddGear)
        val btnViewChecklist = findViewById<Button>(R.id.btnViewChecklist)
        val btnViewDetailedList = findViewById<Button>(R.id.btnViewDetailedList)

        btnAddGear.setOnClickListener {
            val intent = Intent(this, AddGearActivity::class.java)
            startActivity(intent)
        }

        btnViewChecklist.setOnClickListener {
            val intent = Intent(this, ChecklistActivity::class.java)
            startActivity(intent)
        }

        btnViewDetailedList.setOnClickListener {
            val intent = Intent(this, DetailedListActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        updateDashboard()
    }

    private fun updateDashboard() {
        val packedCount = DataManager.getTotalPackedCount()
        val totalCount = DataManager.itemCount
        tvTotalItems.text = getString(R.string.items_packed_status, packedCount, totalCount)
    }
}