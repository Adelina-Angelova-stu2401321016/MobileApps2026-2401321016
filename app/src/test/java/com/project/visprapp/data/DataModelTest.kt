package com.project.visprapp.data

import com.project.visprapp.data.local.Session
import com.project.visprapp.data.local.SessionItem
import com.project.visprapp.data.local.User
import com.project.visprapp.data.model.MainData
import com.project.visprapp.data.model.WordBank
import com.project.visprapp.ui.viewmodel.CapturedWord
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DataModelTest {

    @Test
    fun capturedWord_creation() {
        val now = System.currentTimeMillis()
        val word = CapturedWord(wordText = "Ghost", timestamp = now)
        assertEquals("Ghost", word.wordText)
        assertEquals(now, word.timestamp)
    }

    @Test
    fun capturedWord_equality() {
        val now = System.currentTimeMillis()
        val word1 = CapturedWord(wordText = "Spirit", timestamp = now)
        val word2 = CapturedWord(wordText = "Spirit", timestamp = now)
        assertEquals(word1, word2)
    }

    @Test
    fun user_defaultLoginState() {
        val user = User(
            userId = "test@vispr.com",
            googleId = "testUser",
            email = "test@vispr.com",
            username = "Sadie",
            avatarColor = "#00FFCC"
        )
        assertTrue(user.isLoggedIn)
    }

    @Test
    fun user_emailNormalization() {
        val rawEmail = "  Test.User@Vispr.COM  "
        val cleanEmail = rawEmail.trim().lowercase()
        assertEquals("test.user@vispr.com", cleanEmail)
    }

    @Test
    fun session_defaultTimestamp() {
        val session = Session(
            sessionId = "s123",
            userId = "u123"
        )
        assertTrue(session.dtSaved > 0)
    }

    @Test
    fun sessionItem_properties() {
        val now = System.currentTimeMillis()
        val item = SessionItem(
            wordId = "w123",
            sessionId = "s123",
            dtWord = now,
            wordText = "Apparition",
            notes = "Spotted in room 2"
        )
        assertEquals("w123", item.wordId)
        assertEquals("s123", item.sessionId)
        assertEquals("Apparition", item.wordText)
        assertEquals("Spotted in room 2", item.notes)
    }

    @Test
    fun wordBank_isNotEmpty() {
        assertTrue(WordBank.words.isNotEmpty())
    }

    @Test
    fun wordBank_outOfBoundsFallback() {
        val result = WordBank.words.getOrElse(9999) { "Unknown" }
        assertEquals("Unknown", result)
    }

    @Test
    fun mainData_properties() {
        val data = MainData(title = "Title Text", description = "Desc Text")
        assertEquals("Title Text", data.title)
        assertEquals("Desc Text", data.description)
    }
}
