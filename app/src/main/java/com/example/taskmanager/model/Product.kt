
package com.example.taskmanager.model

data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val image: String = ""
)
