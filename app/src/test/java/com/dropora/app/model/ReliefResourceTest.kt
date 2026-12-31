package com.dropora.app.model

import org.junit.Assert.assertEquals
import org.junit.Test

class ReliefResourceTest {
    @Test
    fun resourceQuantityUpdatesCorrectly() {
        val resource = ReliefResource(1L, "Water Cans", "Water", 50, "cans", "North Hub")
        val updated = resource.copy(quantity = resource.quantity + 10)
        assertEquals(60, updated.quantity)
    }
}
