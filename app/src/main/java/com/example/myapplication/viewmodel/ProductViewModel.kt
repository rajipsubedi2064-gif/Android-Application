package com.example.myapplication.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.ProductModel
import com.example.myapplication.repository.ProductRepo

class ProductViewModel(val repo: ProductRepo) : ViewModel() {
    private val _loading = MutableLiveData<Boolean>()
    val loading: MutableLiveData<Boolean> get() = _loading

    private val _product = MutableLiveData<ProductModel?>()
    val product: MutableLiveData<ProductModel?> get() = _product

    private val _allProducts = MutableLiveData<List<ProductModel>?>()
    val allProducts: MutableLiveData<List<ProductModel>?> get() = _allProducts

    fun addProduct(
        product: ProductModel,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        try {
            repo.addProduct(product) { success, msg ->
                _loading.postValue(false)
                callback(success, msg)
            }
        } catch (e: Exception) {
            _loading.postValue(false)
            callback(false, e.message ?: "Unknown error")
        }
    }

    fun getProductById(
        productId: String,
        callback: (Boolean, String, ProductModel?) -> Unit
    ) {
        _loading.postValue(true)
        try {
            repo.getProductById(productId) { success, msg, prod ->
                _loading.postValue(false)
                if (prod != null) {
                    _product.postValue(prod)
                }
                callback(success, msg, prod)
            }
        } catch (e: Exception) {
            _loading.postValue(false)
            callback(false, e.message ?: "Unknown error", null)
        }
    }

    fun getAllProducts(
        callback: (Boolean, String, List<ProductModel>?) -> Unit
    ) {
        _loading.postValue(true)
        try {
            repo.getAllProducts { success, msg, list ->
                _loading.postValue(false)
                if (list != null) {
                    _allProducts.postValue(list)
                }
                callback(success, msg, list)
            }
        } catch (e: Exception) {
            _loading.postValue(false)
            callback(false, e.message ?: "Unknown error", null)
        }
    }

    fun updateProduct(
        productId: String,
        product: ProductModel,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        try {
            repo.updateProduct(productId, product) { success, msg ->
                _loading.postValue(false)
                callback(success, msg)
            }
        } catch (e: Exception) {
            _loading.postValue(false)
            callback(false, e.message ?: "Unknown error")
        }
    }

    fun deleteProduct(
        productId: String,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        try {
            repo.deleteProduct(productId) { success, msg ->
                _loading.postValue(false)
                callback(success, msg)
            }
        } catch (e: Exception) {
            _loading.postValue(false)
            callback(false, e.message ?: "Unknown error")
        }
    }
}
