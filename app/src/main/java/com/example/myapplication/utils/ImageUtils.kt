package com.example.myapplication.utils

import android.app.Activity
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts

class ImageUtils(private val activity: ComponentActivity, private val context: Activity) {
    private lateinit var pickImageLauncher: ActivityResultLauncher<String>

    fun registerLaunchers(onImagePicked: (Uri?) -> Unit) {
        pickImageLauncher = activity.registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            onImagePicked(uri)
        }
    }

    fun launchImagePicker() {
        pickImageLauncher.launch("image/*")
    }
}
