package com.dropora.app.model

import org.junit.Assert.assertEquals
import org.junit.Test

class ReliefRequestTest {
    @Test
    fun defaultStatusIsPending() {
        val req = ReliefRequest(
            id = 1L,
            requesterName = "Test User",
            phone = "1234567890",
            location = "Ward 1",
            category = "Food",
            urgency = "High",
            details = "Need food packs"
        )
        assertEquals(RequestStatus.PENDING, req.status)
    }
}
