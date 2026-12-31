package com.dropora.app.model

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class VolunteerTest {
    @Test
    fun volunteerAvailabilityCanToggle() {
        val volunteer = Volunteer(1L, "Arjun", "9840122334", "North Zone")
        assertTrue(volunteer.available)
        assertFalse(volunteer.copy(available = false).available)
    }
}
