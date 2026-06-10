package com.example.campsitecommander

object DataManager {
    // Maximum number of items the app can store
    private const val MAX_ITEMS = 100

    // Parallel arrays to store gear information effectively
    // Each index 'i' across these arrays refers to the same item
    val itemNames = arrayOfNulls<String>(MAX_ITEMS)
    val itemCategories = arrayOfNulls<String>(MAX_ITEMS)
    val itemQuantities = IntArray(MAX_ITEMS)
    val itemNotes = arrayOfNulls<String>(MAX_ITEMS)
    val itemPackedStatus = BooleanArray(MAX_ITEMS) { false }
    
    // Tracks the actual number of items currently in the list
    var itemCount = 0

    init {
        // Initialize the arrays with sample data for testing
        addSampleData()
    }

    private fun addSampleData() {
        addItem("Four-Person Tent", "Shelter", 1, "Check all stakes are included")
        addItem("Sleeping Bags", "Shelter", 3, "Cold weather rated")
        addItem("Portable Stove", "Cooking", 1, "Uses propane canisters")
        addItem("First Aid Kit", "First Aid", 1, "Check expiration dates")
        addItem("Rain Jackets", "Clothing", 4, "Lightweight and waterproof")
    }

    /**
     * Adds a new item to the parallel arrays
     */
    fun addItem(name: String, category: String, quantity: Int, notes: String) {
        if (itemCount < MAX_ITEMS) {
            itemNames[itemCount] = name
            itemCategories[itemCount] = category
            itemQuantities[itemCount] = quantity
            itemNotes[itemCount] = notes
            itemPackedStatus[itemCount] = false // New items start as unpacked
            itemCount++
        }
    }

    /**
     * Calculates the total number of items marked as packed
     */
    fun getTotalPackedCount(): Int {
        var count = 0
        // Loop through the parallel arrays up to the current itemCount
        for (i in 0 until itemCount) {
            if (itemPackedStatus[i]) {
                count++
            }
        }
        return count
    }

    /**
     * Removes an item and shifts remaining elements to maintain array integrity
     */
    fun deleteItem(index: Int) {
        if (index in 0 until itemCount) {
            for (i in index until itemCount - 1) {
                itemNames[i] = itemNames[i + 1]
                itemCategories[i] = itemCategories[i + 1]
                itemQuantities[i] = itemQuantities[i + 1]
                itemNotes[i] = itemNotes[i + 1]
                itemPackedStatus[i] = itemPackedStatus[i + 1]
            }
            // Clear the last element and decrement count
            itemNames[itemCount - 1] = null
            itemCategories[itemCount - 1] = null
            itemQuantities[itemCount - 1] = 0
            itemNotes[itemCount - 1] = null
            itemPackedStatus[itemCount - 1] = false
            itemCount--
        }
    }
}