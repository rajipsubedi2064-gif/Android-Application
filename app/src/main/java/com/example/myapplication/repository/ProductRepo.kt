package com.example.myapplication.repository

import com.example.myapplication.model.ProductModel

interface ProductRepo {
    fun addProduct(
        product: ProductModel,
        callback: (Boolean, String) -> Unit
    )
    fun getProductById(
        productId: String,
        callback: (Boolean, String, ProductModel?) -> Unit
    )
    fun getAllProducts(
        callback: (Boolean, String, List<ProductModel>?) -> Unit
    )
    fun updateProduct(
        productId: String,
        product: ProductModel,
        callback: (Boolean, String) -> Unit
    )
    fun deleteProduct(
        productId: String,
        callback: (Boolean, String) -> Unit
    )
}
