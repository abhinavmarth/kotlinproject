
package com.example.taskmanager.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.taskmanager.model.Product
import com.example.taskmanager.viewmodel.ProductViewModel

@Composable
fun AddProductScreen(nav: NavController, vm: ProductViewModel) {

    var title by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {

        TextField(value = title, onValueChange = { title = it }, label = { Text("Title") })
        TextField(value = price, onValueChange = { price = it }, label = { Text("Price") })
        TextField(value = desc, onValueChange = { desc = it }, label = { Text("Description") })

        Spacer(Modifier.height(16.dp))

        Button(onClick = {
            vm.addProduct(Product((0..1000).random(), title, price.toDouble(), desc))
            nav.popBackStack()
        }) {
            Text("Save Product")
        }
    }
}
