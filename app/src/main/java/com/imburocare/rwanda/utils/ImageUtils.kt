package com.imburocare.rwanda.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.media.ExifInterface
import android.net.Uri
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

object ImageUtils {
    
    fun compressImage(imageFile: File, maxWidth: Int = 1024, maxHeight: Int = 1024, quality: Int = 80): File {
        val bitmap = BitmapFactory.decodeFile(imageFile.path)
        val scaledBitmap = scaleBitmap(bitmap, maxWidth, maxHeight)
        
        val compressedFile = File(imageFile.parent, "compressed_${imageFile.name}")
        var outputStream: FileOutputStream? = null
        
        try {
            outputStream = FileOutputStream(compressedFile)
            scaledBitmap.compress(Bitmap.CompressFormat.JPEG, quality, outputStream)
        } catch (e: IOException) {
            e.printStackTrace()
        } finally {
            outputStream?.close()
        }
        
        return compressedFile
    }
    
    private fun scaleBitmap(bitmap: Bitmap, maxWidth: Int, maxHeight: Int): Bitmap {
        val width = bitmap.width
        val height = bitmap.height
        
        val scaleFactor = if (width > height) {
            maxWidth.toFloat() / width
        } else {
            maxHeight.toFloat() / height
        }
        
        val newWidth = (width * scaleFactor).toInt()
        val newHeight = (height * scaleFactor).toInt()
        
        return Bitmap.createScaledBitmap(bitmap, newWidth, newHeight, true)
    }
    
    fun rotateImageIfRequired(imageFile: File): File {
        val exif = ExifInterface(imageFile.path)
        val orientation = exif.getAttributeInt(
            ExifInterface.TAG_ORIENTATION,
            ExifInterface.ORIENTATION_NORMAL
        )
        
        val matrix = Matrix()
        when (orientation) {
            ExifInterface.ORIENTATION_ROTATE_90 -> matrix.postRotate(90f)
            ExifInterface.ORIENTATION_ROTATE_180 -> matrix.postRotate(180f)
            ExifInterface.ORIENTATION_ROTATE_270 -> matrix.postRotate(270f)
            else -> return imageFile
        }
        
        val bitmap = BitmapFactory.decodeFile(imageFile.path)
        val rotatedBitmap = Bitmap.createBitmap(
            bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true
        )
        
        var outputStream: FileOutputStream? = null
        try {
            outputStream = FileOutputStream(imageFile)
            rotatedBitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStream)
        } catch (e: IOException) {
            e.printStackTrace()
        } finally {
            outputStream?.close()
        }
        
        return imageFile
    }
    
    fun getImageSize(file: File): Pair<Int, Int> {
        val options = BitmapFactory.Options().apply {
            inJustDecodeBounds = true
        }
        BitmapFactory.decodeFile(file.path, options)
        return Pair(options.outWidth, options.outHeight)
    }
    
    fun isValidImageFile(file: File): Boolean {
        return file.exists() && file.length() > 0 && 
               (file.extension.equals("jpg", true) || 
                file.extension.equals("jpeg", true) || 
                file.extension.equals("png", true))
    }
}