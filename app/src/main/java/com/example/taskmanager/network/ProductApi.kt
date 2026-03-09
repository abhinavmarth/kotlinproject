
package com.example.taskmanager.network

import com.example.taskmanager.model.Product
import retrofit2.http.GET

interface ProductApi {
    @GET("products")
    suspend fun getProducts(): List<Product>
}
