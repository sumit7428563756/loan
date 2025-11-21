package app.production.loan.components.base64

import android.util.Base64

//object MixedContentParser {
//
//    private val base64Pattern = Regex("""data:image[^;]+;base64,[A-Za-z0-9+/=]+""")
//
//    data class Block(
//        val type: BlockType,
//        val content: String
//    )
//
//    enum class BlockType {
//        TEXT,
//        IMAGE
//    }
//
//
//    fun parse(content: String): List<Block> {
//        val blocks = mutableListOf<Block>()
//        var lastIndex = 0
//
//        base64Pattern.findAll(content).forEach { match ->
//
//            if (match.range.first > lastIndex) {
//                val text = content.substring(lastIndex, match.range.first).trim()
//                if (text.isNotEmpty()) {
//                    blocks.add(Block(BlockType.TEXT, text))
//                }
//            }
//
//
//            blocks.add(Block(BlockType.IMAGE, match.value))
//
//            lastIndex = match.range.last + 1
//        }
//
//
//        if (lastIndex < content.length) {
//            val remainingText = content.substring(lastIndex).trim()
//            if (remainingText.isNotEmpty()) {
//                blocks.add(Block(BlockType.TEXT, remainingText))
//            }
//        }
//
//        return blocks
//    }
//}


object MixedContentParser {


    private val fullImgTagPattern = Regex(
        """<img[^>]+src=["'](data:image[^"']+;base64,[A-Za-z0-9+/=]+)["'][^>]*>""",
        RegexOption.IGNORE_CASE
    )

    private val base64Extractor = Regex("""data:image[^;]+;base64,[A-Za-z0-9+/=]+""")

    data class Block(
        val type: BlockType,
        val content: String
    )

    enum class BlockType {
        TEXT,
        IMAGE
    }

    fun parse(content: String): List<Block> {
        val blocks = mutableListOf<Block>()
        var lastIndex = 0

        fullImgTagPattern.findAll(content).forEach { match ->


            if (match.range.first > lastIndex) {
                val text = content.substring(lastIndex, match.range.first).trim()
                if (text.isNotEmpty()) {
                    blocks.add(Block(BlockType.TEXT, text))
                }
            }


            val base64 = base64Extractor.find(match.value)?.value
            if (base64 != null) {
                blocks.add(Block(BlockType.IMAGE, base64))
            }

            lastIndex = match.range.last + 1
        }


        if (lastIndex < content.length) {
            val remainingText = content.substring(lastIndex).trim()
            if (remainingText.isNotEmpty()) {
                blocks.add(Block(BlockType.TEXT, remainingText))
            }
        }

        return blocks
    }
}

