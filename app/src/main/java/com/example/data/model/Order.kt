package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class Order(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val customerId: Int,
    val biomassType: String,
    val quantity: Double,
    val totalPrice: Double,
    val status: String,
    val orderDate: Long = System.currentTimeMillis(),
    val notes: String = ""
)
