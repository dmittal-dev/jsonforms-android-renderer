package com.flow.jsonforms.validation

/** Result of a single validation check. */
sealed class ValidationResult {
    /** The value passed validation. */
    data object Valid : ValidationResult()

    /**
     * The value failed validation.
     *
     * @param message Human-readable error message.
     */
    data class Invalid(val message: String) : ValidationResult()
}
