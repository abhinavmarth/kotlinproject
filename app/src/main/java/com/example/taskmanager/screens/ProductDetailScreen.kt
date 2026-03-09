
package com.example.taskmanager.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProductDetailScreen(title: String, price: String, desc: String) {

    Column(Modifier.padding(16.dp)) {
        Text("Title: $title")
        Spacer(Modifier.height(8.dp))
        Text("Price: ₹$price")
        Spacer(Modifier.height(8.dp))
        Text("Description: $desc")
    }
}
