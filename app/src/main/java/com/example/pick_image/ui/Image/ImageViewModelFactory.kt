package com.example.pick_image.ui.Image

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.pick_image.data.repository.ImageRepository

class ImageViewModelFactory(private val repository: ImageRepository): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(ImageViewModel::class.java))
        {
            @Suppress("UNCHECKED_CAST")
            return ImageViewModel(repo = repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel Class")
    }
}