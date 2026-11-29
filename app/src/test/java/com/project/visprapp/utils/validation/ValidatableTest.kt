package com.project.visprapp.utils.validation

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidatableTest {

    @Test
    fun validateEmail_valid() {
        val result = Validatable.validateEmail("test@vispr.com")
        assertTrue(result.isValid)
    }

    @Test
    fun validateEmail_empty() {
        val result = Validatable.validateEmail("")
        assertFalse(result.isValid)
    }

    @Test
    fun validateEmail_malformed() {
        val result = Validatable.validateEmail("testvispr")
        assertFalse(result.isValid)
    }

    @Test
    fun validateUsername_valid() {
        val result = Validatable.validateUsername("Sadie_99")
        assertTrue(result.isValid)
    }

    @Test
    fun validateUsername_empty() {
        val result = Validatable.validateUsername("")
        assertFalse(result.isValid)
    }

    @Test
    fun validateUsername_tooShort() {
        val result = Validatable.validateUsername("Sa")
        assertFalse(result.isValid)
    }

    @Test
    fun validateUsername_tooLong() {
        val result = Validatable.validateUsername("Sadie_1234567890123456789")
        assertFalse(result.isValid)
    }

    @Test
    fun validateNote_valid() {
        val shortNote = "A".repeat(200)
        val result = Validatable.validateNote(shortNote)
        assertTrue(result.isValid)
    }

    @Test
    fun validateNote_exceedsLimit() {
        val longNote = "A".repeat(251)
        val result = Validatable.validateNote(longNote)
        assertFalse(result.isValid)
    }
}
