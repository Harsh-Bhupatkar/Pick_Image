package com.example.pick_image

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import com.example.pick_image.data.repository.ImageRepository
import com.example.pick_image.ui.Image.ImageScreen
import com.example.pick_image.ui.Image.ImageViewModel
import com.example.pick_image.ui.Image.ImageViewModelFactory
import com.example.pick_image.ui.theme.Pick_ImageTheme

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
class MainActivity : ComponentActivity() {

    val viewModel: ImageViewModel by viewModels{
        val repository = ImageRepository(applicationContext)
        ImageViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pick_ImageTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    ImageScreen(
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}

