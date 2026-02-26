package com.example.pick_image.utils

import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import android.os.Environment
import android.provider.MediaStore
import java.io.File
import java.io.FileOutputStream

object FileUtils {

    //creates an empty file in internal storage to save image
    //this method is used to save image into internal memory captured from camera
    fun createImageFileInternal(context: Context) : File{
        val imageDir = File(context.filesDir,"images") //it will create file at this path /data/data/com.example.pick_image/files/images
        if(!imageDir.exists()) imageDir.mkdirs() //if image directory does not exists new directory will be created...
        return File(imageDir,"photo_${System.currentTimeMillis()}.jpg") // it will create file and name it as photo_currentTime.jpg
    }

    //creates an empty file in external storage to save image
    //this method is use to save image into external memory captured from camera
    fun createImageFileExternal(context: Context) : File{
        val imageDir = File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES),"images")
        if(!imageDir.exists()) imageDir.mkdirs()
        return File(imageDir,"photo_${System.currentTimeMillis()}.jpg")
    }

//
//     WHY BITMAP?
//
//     When user picks an image from gallery, Android gives us a URI
//     (content://media/external/images/media/1234) which is just an
//     address/pointer to the image — not the actual image data.
//
//     To save a copy of this image to our own storage (internal/external/gallery),
//     we need the actual image data. So we:
//     1. Read from URI → convert to Bitmap (actual image data in memory)
//     2. Write Bitmap → save to our desired storage location
//
//     NOTE: In real world apps, you would just use the URI directly to
//     display or upload the image without saving a copy. We are saving
//     a copy here purely for learning purposes — to understand how
//     internal, external, and gallery storage works in Android.
//

    //saves bitmap to internal storage
    //this method is use to save image into internal memory for gallery picker
    fun saveBitmapInternal (context: Context,bitmap: Bitmap):String{
        val imageDir = File(context.filesDir,"images")
        if(!imageDir.exists()) imageDir.mkdirs()
        val file = File(imageDir,"photo_${System.currentTimeMillis()}.jpg")
        FileOutputStream(file).use{
            out->
            bitmap.compress(Bitmap.CompressFormat.JPEG,100,out)
        }
        return file.absolutePath
    }

    //saves bitmap to external storage
    //this method is use to save image into external memory for gallery picker
    fun saveBitmapExternal (context: Context,bitmap: Bitmap):String{
        val imageDir = File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES),"images")
        if(!imageDir.exists()) imageDir.mkdirs()
        val file = File(imageDir,"photo_${System.currentTimeMillis()}.jpg")
        FileOutputStream(file).use{
                out->
            bitmap.compress(Bitmap.CompressFormat.JPEG,100,out)
        }
        return file.absolutePath
    }

    //saves bitmap to gallery using Mediastore

    fun saveBitmapToGallery(context: Context,bitmap: Bitmap):String{

        //ContentValues is a simple key-value map which contains information about file which mediastore requires
        //when we want to insert or update the data.

        val values = ContentValues().apply {
            put(MediaStore.Images.Media.DISPLAY_NAME,"photo_${System.currentTimeMillis()}.jpg") // file name
            put(MediaStore.Images.Media.MIME_TYPE,"image/jpeg") // file type MIME_TYPE tells Android what type of file you are saving.
            put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES) // file path
        }


        //contentresolver works as a bridge between content provider and mediastore....

        val uri: Uri? = context.contentResolver.insert(
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI,values
        )

        //openOutputStream gives us stream to write image into uri based resources like saving image into media store etc...

        uri?.let {
            context.contentResolver.openOutputStream(it)?.use{
                out->
                bitmap.compress(Bitmap.CompressFormat.JPEG,100,out)
            }
        }

        return uri?.toString() ?: "Failed to save image to Gallery"
    }

}