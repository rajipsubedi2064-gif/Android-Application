package com.example.myapplication.repository

import android.content.Context
import android.net.Uri

interface CommonRepo {
    fun uploadImage(context: Context, imageUri: Uri, callback: (String?) -> Unit)
}
