package com.example.pick_image.ui.Image

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import android.Manifest

@Composable
fun ImageScreen(viewModel: ImageViewModel) {

    val context = LocalContext.current
    val imageUri by viewModel.imageUri.collectAsState()
    val savedPath by viewModel.savedPath.collectAsState()

    //select an option
    var selectedOption by remember { mutableStateOf(StorageOption.INTERNAL) }

    //Launcher for Gallery
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) {
        uri ->
        uri?.let {
            viewModel.onImagePickedFromGallery(it)
        }
    }

    //Launcher for Camera
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) {
        success->
        if(success) {
            viewModel.onImageCaptureFromCamera()
        }

    }

    //camera permission
    val cameraPermission = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) {
        isGranted ->
        if(isGranted)
        {
            val uri = viewModel.createCameraUri(
                context = context,
                saveToExternal = selectedOption == StorageOption.EXTERNAL
            )
            cameraLauncher.launch(uri)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Pick a Image",
            color = Color.Black,
            fontSize = 25.sp,
        )

        //Pick from gallery and camera button
        Row(
         modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        )
        {
            Button(
                onClick = {
                    galleryLauncher.launch(
                        input = "image/*"
                    )
                }
            ) {
                Text("Pick image from gallery")
            }

            Button(
                onClick = {

                    cameraPermission.launch(Manifest.permission.CAMERA) //we have use this instead of android.permission.CAMERA to avoid typo
                }
            ) {
                Text("Pick image from camera")
            }
        }

            //storage options
            Text("Save to", fontSize = 16.sp)
            StorageOption.entries.forEach { option ->
                Row(verticalAlignment = Alignment.CenterVertically)
                {
                    RadioButton(
                        selected = selectedOption == option,
                        onClick = {selectedOption = option}
                    )
                    Text(option.name)
                }
            }

            //save button
            Button(
                onClick = {
                    viewModel.saveImage(
                        context = context,
                        storageOption = selectedOption
                    )
                },
                enabled = imageUri != null
            ) {
                Text("Save")
            }

            //Image preview
            imageUri?.let {
                uri ->
                Text(
                    text = "Preview of Image",
                    fontSize = 20.sp
                )
                Image(
                    painter = rememberAsyncImagePainter(uri), // rememberAsyncImagePainter is from Coil library.
                                                                        // It loads image from URI asynchronously on background thread and returns a Painter for Compose Image composable to display
                    contentDescription = "Selected Image",
                    modifier = Modifier.fillMaxWidth().height(250.dp)

                )

            }

            //saved path
            savedPath?.let {
                Text("Saved Path:")
                Text(it, color = Color.Blue)
            }



    }

}