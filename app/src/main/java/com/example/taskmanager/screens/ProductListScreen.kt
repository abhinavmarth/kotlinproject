
package com.example.taskmanager.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.taskmanager.viewmodel.ProductViewModel

@Composable
fun ProductListScreen(nav: NavController, vm: ProductViewModel) {

    LaunchedEffect(true) {
        vm.loadProducts()
    }

    Column(Modifier.padding(16.dp)) {

        Button(onClick = { nav.navigate("add") }) {
            Text("Add Product")
        }
        Spacer(Modifier.height(16.dp))
        LazyColumn {
            items(vm.products) { product ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable {
                            nav.navigate("detail/${product.title}/${product.price}/${product.description}")
                        }
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text(product.title)
                        Text("₹${product.price}")
                        Button(onClick = { vm.deleteProduct(product) }) {
                            Text("Delete")
                        }
                    }
                }
            }
        }
    }
}
