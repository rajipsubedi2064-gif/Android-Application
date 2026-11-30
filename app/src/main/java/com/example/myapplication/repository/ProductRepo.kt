package com.example.myapplication.repository

import com.example.myapplication.model.ProductModel

interface ProductRepo {
    // Product Management
    fun addProductToDatabase(product: ProductModel)
    fun getProduct(productId: String)
    fun getAllProducts()
    fun updateProduct(product: ProductModel)
    fun editProduct(productId: String, product: ProductModel)
    fun deleteProduct(productId: String)

    // Product Details
    fun searchProduct(productName: String)
    fun getProductsByPrice(price: Double)
    fun getProductsByName(productName: String)

    // Product Status
    fun checkProductExists(productId: String)

}