package com.app.zimprofessionals.profile.data

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.OpenableColumns
import com.app.zimprofessionals.model.*
import com.app.zimprofessionals.util.wrapEspressoIdlingResource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import javax.inject.Inject


class ProfileRepository @Inject constructor(private val dataSource: AbstractProfileDataSource) :
    AbstractProfileRepository {

    override suspend fun getSkills(): Result<List<Skill>> = wrapEspressoIdlingResource {
        return@wrapEspressoIdlingResource dataSource.getSkills()
    }

    override suspend fun getProfessions(): Result<List<Profession>> = wrapEspressoIdlingResource {
        return@wrapEspressoIdlingResource dataSource.getProfessions()
    }

    override suspend fun getProfile(): Result<Profile> = wrapEspressoIdlingResource {
        return@wrapEspressoIdlingResource dataSource.getProfile()
    }

    override suspend fun updateProfile(profile: Profile): Result<Profile> =
        wrapEspressoIdlingResource {
            return@wrapEspressoIdlingResource dataSource.updateProfile(profile)
        }

    override suspend fun updateProfilePicture(imageFile: File): Result<ProfilePicture> =
        dataSource.updateProfilePicture(imageFile)

    override suspend fun createFileFromUri(context: Context, uri: Uri): File =
        withContext(Dispatchers.IO) {
            val destinationFilename =
                File(context.filesDir.path + File.separatorChar + queryName(context, uri))
            try {
                context.contentResolver.openInputStream(uri).use {
                    it?.let { createFileFromStream(it, destinationFilename) };
                }
            } catch (exception: Exception) {
                exception.printStackTrace();
            }
            return@withContext destinationFilename
        }

    override suspend fun deleteAccount(comment: Comment): Result<DeleteAccount> =
        wrapEspressoIdlingResource {
            return@wrapEspressoIdlingResource dataSource.deleteAccount(comment)
        }

    override suspend fun createScaledBitmap(
        requiredWidth: Int,
        requiredHeight: Int,
        file: File
    ): Bitmap? {
        var bitmap: Bitmap?
        withContext(Dispatchers.Default) {
            bitmap = BitmapFactory.Options().run {
                inJustDecodeBounds = true
                BitmapFactory.decodeFile(file.absolutePath, this)

                // Calculate inSampleSize
                inSampleSize = calculateInSampleSize(this, requiredWidth, requiredHeight)
                // Decode bitmap with inSampleSize set
                inJustDecodeBounds = false
                BitmapFactory.decodeFile(file.absolutePath, this)
            }
        }
        return bitmap
    }

    override suspend fun createFileFromBitmap(bitmap: Bitmap, context: Context): File =
        withContext(Dispatchers.IO) {
            val file = File.createTempFile("user_avatar", ".jpg", context.cacheDir).apply {
                createNewFile()
                deleteOnExit()
            }
            val outputStream = FileOutputStream(file)

            bitmap.compress(Bitmap.CompressFormat.JPEG, 50, outputStream)
            outputStream.flush()
            outputStream.close()

            return@withContext file
        }


    private fun calculateInSampleSize(
        options: BitmapFactory.Options,
        reqWidth: Int,
        reqHeight: Int
    ): Int {
        // Raw height and width of image
        val (height: Int, width: Int) = options.run { outHeight to outWidth }
        var inSampleSize = 1

        if (height > reqHeight || width > reqWidth) {

            val halfHeight: Int = height / 2
            val halfWidth: Int = width / 2

            // Calculate the largest inSampleSize value that is a power of 2 and keeps both
            // height and width larger than the requested height and width.
            while (halfHeight / inSampleSize >= reqHeight && halfWidth / inSampleSize >= reqWidth) {
                inSampleSize *= 2
            }
        }

        return inSampleSize
    }

    private fun createFileFromStream(inputStream: InputStream, destinationFilename: File) {
        try {
            FileOutputStream(destinationFilename).use { outputStream ->
                val buffer = ByteArray(4096)
                var length: Int
                while (inputStream.read(buffer).also { length = it } > 0) {
                    outputStream.write(buffer, 0, length)
                }
                outputStream.flush()
            }
        } catch (exception: Exception) {
            exception.printStackTrace()
        }
    }

    private fun queryName(context: Context, uri: Uri): String {
        context.contentResolver.query(
            uri,
            null,
            null,
            null,
            null
        )!!.use { cursor ->
            val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
            cursor.moveToFirst()
            return cursor.getString(nameIndex)
        }
    }
}

// TODO: Move the logic to the local datasource layer.