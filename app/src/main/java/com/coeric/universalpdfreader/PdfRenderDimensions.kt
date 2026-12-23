package com.coeric.universalpdfreader

import kotlin.math.sqrt

data class PdfRenderDimensions(val width: Int, val height: Int)

object PdfRenderDimensions {
    fun calculate(
        pageWidth: Int,
        pageHeight: Int,
        maxWidth: Int,
        maxPixels: Int
    ): PdfRenderDimensions {
        require(pageWidth > 0) { "Page width must be positive" }
        require(pageHeight > 0) { "Page height must be positive" }
        require(maxWidth > 0) { "Maximum width must be positive" }
        require(maxPixels > 0) { "Pixel budget must be positive" }

        val widthScale = maxWidth.toDouble() / pageWidth
        val pixelScale = sqrt(maxPixels.toDouble() / (pageWidth.toDouble() * pageHeight))
        val scale = minOf(1.0, widthScale, pixelScale)

        var width = (pageWidth * scale).toInt().coerceAtLeast(1)
        var height = (pageHeight * scale).toInt().coerceAtLeast(1)
        while (width.toLong() * height.toLong() > maxPixels.toLong()) {
            if (width >= height && width > 1) {
                width--
            } else if (height > 1) {
                height--
            } else {
                break
            }
        }
        return PdfRenderDimensions(width, height)
    }
}
