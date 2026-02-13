package com.flow.jsonforms.validation.rules

import com.flow.jsonforms.core.schema.JsonSchemaProperty
import com.flow.jsonforms.validation.ValidationResult
import com.flow.jsonforms.validation.ValidationRule

/** Validates that a string value meets the minimum length requirement. */
class MinLengthRule : ValidationRule {

    override fun validate(
        value: Any?,
        property: JsonSchemaProperty,
        required: Boolean,
    ): ValidationResult {
        val minLength = property.minLength ?: return ValidationResult.Valid
        if (value == null) return ValidationResult.Valid // RequiredRule handles null checks

        val stringValue = value as? String ?: return ValidationResult.Valid

        return if (stringValue.length >= minLength) {
            ValidationResult.Valid
        } else {
            ValidationResult.Invalid(
                "${property.title ?: "This field"} must be at least $minLength characters"
            )
        }
    }
}
