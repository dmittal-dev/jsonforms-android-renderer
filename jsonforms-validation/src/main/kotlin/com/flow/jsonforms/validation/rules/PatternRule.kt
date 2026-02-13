package com.flow.jsonforms.validation.rules

import com.flow.jsonforms.core.schema.JsonSchemaProperty
import com.flow.jsonforms.validation.ValidationResult
import com.flow.jsonforms.validation.ValidationRule

/** Validates that a string value matches the specified regex pattern. */
class PatternRule : ValidationRule {

    override fun validate(
        value: Any?,
        property: JsonSchemaProperty,
        required: Boolean,
    ): ValidationResult {
        val pattern = property.pattern ?: return ValidationResult.Valid
        if (value == null) return ValidationResult.Valid

        val stringValue = value as? String ?: return ValidationResult.Valid
        if (stringValue.isEmpty()) return ValidationResult.Valid

        return try {
            val regex = Regex(pattern)
            if (regex.containsMatchIn(stringValue)) {
                ValidationResult.Valid
            } else {
                ValidationResult.Invalid(
                    "${property.title ?: "This field"} does not match the required pattern"
                )
            }
        } catch (_: Exception) {
            ValidationResult.Valid // Invalid pattern in schema should not block the user
        }
    }
}
