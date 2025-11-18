package app.production.loan.components.base64

import android.util.Base64

object MixedContentParser {

    private val base64Pattern = Regex("""data:image[^;]+;base64,[A-Za-z0-9+/=]+""")

    data class Block(
        val type: BlockType,
        val content: String
    )

    enum class BlockType {
        TEXT,
        IMAGE
    }

    /** Split text into ordered blocks (text + base64 images) */
    fun parse(content: String): List<Block> {
        val blocks = mutableListOf<Block>()
        var lastIndex = 0

        base64Pattern.findAll(content).forEach { match ->

            // TEXT before this image
            if (match.range.first > lastIndex) {
                val text = content.substring(lastIndex, match.range.first).trim()
                if (text.isNotEmpty()) {
                    blocks.add(Block(BlockType.TEXT, text))
                }
            }

            // IMAGE block
            blocks.add(Block(BlockType.IMAGE, match.value))

            lastIndex = match.range.last + 1
        }

        // Remaining text
        if (lastIndex < content.length) {
            val remainingText = content.substring(lastIndex).trim()
            if (remainingText.isNotEmpty()) {
                blocks.add(Block(BlockType.TEXT, remainingText))
            }
        }

        return blocks
    }
}
