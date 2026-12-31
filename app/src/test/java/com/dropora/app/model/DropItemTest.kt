package com.dropora.app.model

import org.junit.Assert.assertEquals
import org.junit.Test

class DropItemTest {
    @Test
    fun dropItemStoresFieldsCorrectly() {
        val item = DropItem(1L, "Note Title", "Sample body", DropType.NOTE, "Just now")
        assertEquals(1L, item.id)
        assertEquals("Note Title", item.title)
        assertEquals(DropType.NOTE, item.type)
    }
}
