package com.example.myapplication.viewmodel

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import com.example.myapplication.repository.CommonRepo

class CommonViewModel(private val repo: CommonRepo) : ViewModel() {
    fun uploadImage(context: Context, uri: Uri, callback: (String?) -> Unit) {
        repo.uploadImage(context, uri, callback)
    }
}
