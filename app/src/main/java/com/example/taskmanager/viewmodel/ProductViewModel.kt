
package com.example.taskmanager.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.taskmanager.model.Product
import com.example.taskmanager.network.RetrofitClient
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateListOf

class ProductViewModel : ViewModel() {
    var products = mutableStateListOf<Product>()
        private set
    fun loadProducts() {
        viewModelScope.launch {
            try {
                val result = RetrofitClient.api.getProducts()
                products.clear()
                products.addAll(result)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    fun addProduct(product: Product) {
        products.add(product)
    }
    fun deleteProduct(product: Product) {
        products.remove(product)
    }
}
