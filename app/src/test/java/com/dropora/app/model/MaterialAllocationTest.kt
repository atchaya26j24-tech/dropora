package com.dropora.app.model

import org.junit.Assert.assertEquals
import org.junit.Test

class MaterialAllocationTest {
    @Test
    fun defaultAllocationStatusIsDispatched() {
        val alloc = MaterialAllocation(1L, "Rice", 20, "packs", "Arjun", "Ward 4")
        assertEquals(AllocationStatus.DISPATCHED, alloc.status)
    }
}
