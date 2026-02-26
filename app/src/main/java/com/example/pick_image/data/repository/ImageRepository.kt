package com.example.pick_image.data.repository

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import com.example.pick_image.utils.FileUtils
import java.io.File

class ImageRepository(private val context: Context) {

    //in this reposity we will define the necessary functions whichi will help us to perform operations


    //creating file for image captured by camera(internal storage)
    fun createCameraFileInternal(): File {
        return FileUtils.createImageFileInternal(context = context)
    }

    //creating file for image captured by camera(external storage)
    fun createCameraFileExternal(): File{
        return FileUtils.createImageFileExternal(context = context)
    }

    //below functions are worked with gallery picker

    //save image to internal storage
    fun saveToInternal(uri: Uri): String
    {
        val bitmap = getBitmapFromUri(uri)
        return FileUtils.saveBitmapInternal(
            context = context,
            bitmap = bitmap
        )
    }
    //save image to external storage
    fun saveToExternal(uri: Uri): String
    {
        val bitmap = getBitmapFromUri(uri)
        return FileUtils.saveBitmapExternal(
            context = context,
            bitmap = bitmap
        )
    }

    //save to gallery using Mediastore
    fun saveToGallery(uri: Uri):String{

        val bitmap = getBitmapFromUri(uri)
        return FileUtils.saveBitmapToGallery(
            context = context,
            bitmap = bitmap
        )
    }





    //this function will convert uri to bitmap

//    ## Visual flow:

//    URI
//    ↓
//    contentResolver.openInputStream() it will open stream of raw bytes
//    ↓
//    Raw bytes stream
//    ↓
//    BitmapFactory.decodeStream() it will convert raw bytes stream into bitmap so that android can understand the image
//    ↓
//    Bitmap (usable image in memory)
    private fun getBitmapFromUri(uri: Uri): Bitmap {
        val inputStream = context.contentResolver.openInputStream(uri)
        return  BitmapFactory.decodeStream(inputStream)
    }


}