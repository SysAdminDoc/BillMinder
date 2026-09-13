package com.sysadmindoc.billminder.ui.theme

import androidx.compose.ui.graphics.Color
import org.junit.Assert.assertEquals
import org.junit.Test

class ColorTest {
    @Test
    fun `packed Compose colors survive database round trip`() {
        val stored = CatBlue.value.toLong()

        assertEquals(CatBlue.value, storedBillColor(stored).value)
    }

    @Test
    fun `legacy ARGB colors remain readable`() {
        val stored = 0xFF89B4FAL

        assertEquals(Color(0xFF89B4FA).value, storedBillColor(stored).value)
    }
}
