package com.project.visprapp.utils.validation

interface Validatable {
    fun validate(): ValidationRule

    companion object {
        val EMAIL_REGEX = Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")
        val USERNAME_REGEX = Regex("^[a-zA-Z0-9_]{3,20}$")
        const val MAX_NOTE_LENGTH = 250

        fun validateEmail(email: String): ValidationRule {
            val trimmed = email.trim()
            return when {
                trimmed.isEmpty() -> ValidationRule(false, "Email address cannot be empty.")
                !EMAIL_REGEX.matches(trimmed) -> ValidationRule(false, "Please enter a valid email address.")
                else -> ValidationRule(true)
            }
        }

        fun validateUsername(username: String): ValidationRule {
            val trimmed = username.trim()
            return when {
                trimmed.isEmpty() -> ValidationRule(false, "Username cannot be empty.")
                trimmed.length < 3 -> ValidationRule(false, "Username must be at least 3 characters long.")
                trimmed.length > 20 -> ValidationRule(false, "Username cannot exceed 20 characters.")
                !USERNAME_REGEX.matches(trimmed) -> ValidationRule(
                    false,
                    "Username can only contain letters, numbers, and underscores."
                )
                else -> ValidationRule(true)
            }
        }

        fun validateNote(note: String): ValidationRule {
            return when {
                note.length > MAX_NOTE_LENGTH -> ValidationRule(
                    false,
                    "Note cannot exceed $MAX_NOTE_LENGTH characters."
                )
                else -> ValidationRule(true)
            }
        }
    }
}
