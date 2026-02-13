package com.flow.jsonforms.validation.rules

import com.flow.jsonforms.core.schema.JsonSchemaProperty
import com.flow.jsonforms.validation.ValidationResult
import com.flow.jsonforms.validation.ValidationRule

/** Validates that a string value does not exceed the maximum length. */
class MaxLengthRule : ValidationRule {

    override fun validate(
        value: Any?,
        property: JsonSchemaProperty,
        required: Boolean,
    ): ValidationResult {
        val maxLength = property.maxLength ?: return ValidationResult.Valid
        if (value == null) return ValidationResult.Valid

        val stringValue = value as? String ?: return ValidationResult.Valid

        return if (stringValue.length <= maxLength) {
            ValidationResult.Valid
        } else {
            ValidationResult.Invalid(
                "${property.title ?: "This field"} must be at most $maxLength characters"
            )
        }
    }
}
