package app.production.loan.components.base64

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Base64


object Base64ImageDecoder {


    fun isBase64Image(text: String): Boolean {
        return text.startsWith("data:image") || text.contains("base64,")
    }


    fun extractBase64(text: String): String {
        return text.substringAfter("base64,", "")
    }


    fun decodeToBitmap(base64: String): Bitmap? {
        return try {
            val bytes = Base64.decode(base64, Base64.DEFAULT)
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
        } catch (e: Exception) {
            null
        }
    }
}
