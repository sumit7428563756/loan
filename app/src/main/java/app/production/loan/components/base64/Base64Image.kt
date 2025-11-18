package app.production.loan.components.base64

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.dp
//
//@Composable
//fun Base64Image(raw: String) {
//
//    if (!Base64ImageDecoder.isBase64Image(raw)) {
//        return
//    }
//
//    val base64 = Base64ImageDecoder.extractBase64(raw)
//    val bitmap = Base64ImageDecoder.decodeToBitmap(base64)
//
//    if (bitmap != null) {
//        Image(
//            bitmap = bitmap.asImageBitmap(),
//            contentDescription = null,
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(10.dp)
//        )
//    }
//}

@Composable
fun Base64Image(raw: String) {
    val base64 = Base64ImageDecoder.extractBase64(raw)
    val bitmap = Base64ImageDecoder.decodeToBitmap(base64)
    if (bitmap != null) {
        Image(
            bitmap = bitmap.asImageBitmap(),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        )
    }
}

