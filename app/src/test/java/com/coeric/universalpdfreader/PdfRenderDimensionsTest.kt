package com.coeric.universalpdfreader

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PdfRenderDimensionsTest {
    @Test
    fun scalesToRequestedWidthWithoutChangingPageShape() {
        val result = PdfRenderDimensions.calculate(
            pageWidth = 2400,
            pageHeight = 1600,
            maxWidth = 1200,
            maxPixels = 4_000_000
        )

        assertEquals(1200, result.width)
        assertEquals(800, result.height)
    }

    @Test
    fun capsPixelCountForExtremelyTallPages() {
        val pixelBudget = 4_000_000L
        val result = PdfRenderDimensions.calculate(
            pageWidth = 10_000,
            pageHeight = 100_000,
            maxWidth = 1600,
            maxPixels = pixelBudget.toInt()
        )

        assertTrue(result.width.toLong() * result.height <= pixelBudget)
        assertTrue(result.width > 0)
        assertTrue(result.height > 0)
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsInvalidPageDimensions() {
        PdfRenderDimensions.calculate(
            pageWidth = 0,
            pageHeight = 100,
            maxWidth = 1200,
            maxPixels = 4_000_000
        )
    }
}
