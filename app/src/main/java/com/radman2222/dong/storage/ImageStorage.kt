package com.radman2222.dong.storage

import android.content.Context
import android.net.Uri
import java.io.File
import java.util.UUID

class ImageStorage(
    private val context: Context
) {

    private val groupsFolder = File(context.filesDir, "groups")

    init {
        if (!groupsFolder.exists()) {
            groupsFolder.mkdirs()
        }
    }

    fun saveGroupImage(uri: Uri): String {

        val extension = context.contentResolver
            .getType(uri)
            ?.substringAfter("/")
            ?: "jpg"

        val fileName = "${UUID.randomUUID()}.$extension"

        val destination = File(groupsFolder, fileName)

        context.contentResolver.openInputStream(uri)?.use { input ->

            destination.outputStream().use { output ->

                input.copyTo(output)

            }

        }

        return "groups/$fileName"
    }

    fun getGroupImage(path: String): File {

        return File(context.filesDir, path)

    }

    fun deleteGroupImage(path: String) {

        File(context.filesDir, path).delete()

    }

}