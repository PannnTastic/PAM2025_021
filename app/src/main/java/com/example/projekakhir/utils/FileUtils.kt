package com.example.projekakhir.utils

import android.content.Context
import android.icu.text.SimpleDateFormat
import android.net.Uri
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import java.util.Date
import java.util.Locale

object FileUtils {
    fun uriToFile(imageUri: Uri, context: Context): File{
        val myFile = createCutomTempFile(context)

        val inputStream = context.contentResolver.openInputStream(imageUri) as InputStream
        val outputStream = FileOutputStream(myFile)
        val buffer = ByteArray(5120)
        var length: Int
        while (
            inputStream.read(buffer).also { length = it } > 0)
            outputStream.write(buffer,0,length)
        outputStream.close()
        inputStream.close()
        return myFile


    }
}

private fun  createCutomTempFile(context: Context): File{
    val storageDir: File? = context.externalCacheDir
    return File.createTempFile(timeStamp,".jpg", storageDir)
}

private val timeStamp : String = SimpleDateFormat("dd-MM-yyyy", Locale.US).format(Date())