package com.example.myapplication.repository

import android.content.Context
import android.net.Uri

class CommonRepoImpl : CommonRepo {
    private val imageRepo: ImageRepo = ImageRepoImpl()

    override fun uploadImage(context: Context, imageUri: Uri, callback: (String?) -> Unit) {
        imageRepo.uploadImage(context, imageUri, callback)
    }
}
