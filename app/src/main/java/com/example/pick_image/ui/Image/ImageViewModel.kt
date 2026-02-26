package com.example.pick_image.ui.Image

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModel
import com.example.pick_image.data.repository.ImageRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.io.File

class ImageViewModel (private val repo: ImageRepository): ViewModel()
{
    //It stores selected/captured image uri...
    private val _imageUri = MutableStateFlow<Uri?>(null)
    val imageUri: StateFlow<Uri?> = _imageUri

    //It stores saved image path to display in UI
    private val _savedPath = MutableStateFlow<String?>(null)
    val savedPath: StateFlow<String?> = _savedPath

    //it stores temporary camera file uri
    private var cameraFileUri: Uri? = null

    //called when user picks image from gallery
    fun onImagePickedFromGallery(uri: Uri){
        _imageUri.value = uri
        _savedPath.value = null
    }

    //called when user captured image from camera...
    fun onImageCaptureFromCamera(){
        _imageUri.value = cameraFileUri
        _savedPath.value = null
    }


    //this function will return uri for the image captured from camera.
    //what happens:
    // when user opens a camera app to capture image we have to tell camera where to store the image
    //we have created createCameraFileInternal in repository which gives path of empty file.
    // we can't directly give it to the camera app due to security reason.
    //That's why we have used FileProvider.getUriForFile() it will convert path into uri.


//    Full flow:
//    Create empty file
//      ↓
//    FileProvider converts file path
//    to secure content URI
//      ↓
//    Pass URI to camera app
//      ↓
//    Camera writes photo into that URI
//      ↓
//    We already have the URI stored
//    so we know where photo is saved
//      ↓
//    Display image from that URI
    fun createCameraUri(context: Context,saveToExternal: Boolean): Uri{
        val file: File = if(saveToExternal)
        {
            repo.createCameraFileExternal()
        }
        else
        {
            repo.createCameraFileInternal()
        }

        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider", //this must match with manifest file...
            file
        )
        cameraFileUri = uri
        return uri
    }

    //saves image to selected storage option by user
    fun saveImage(context: Context,storageOption: StorageOption)
    {
        val uri = _imageUri.value ?: return
        val path = when(storageOption)
        {
            StorageOption.INTERNAL -> repo.saveToInternal(uri)
            StorageOption.EXTERNAL -> repo.saveToExternal(uri)
            StorageOption.GALLERY -> repo.saveToGallery(uri)
        }

        _savedPath.value = path
    }



}

enum class StorageOption{
    INTERNAL,
    EXTERNAL,
    GALLERY
}