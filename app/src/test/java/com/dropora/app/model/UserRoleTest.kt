package com.dropora.app.model

import org.junit.Assert.assertEquals
import org.junit.Test

class UserRoleTest {
    @Test
    fun userRoleLabelsAreCorrect() {
        assertEquals("Admin", UserRole.ADMIN.label)
        assertEquals("Volunteer", UserRole.VOLUNTEER.label)
    }
}
