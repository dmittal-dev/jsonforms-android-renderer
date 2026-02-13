package com.flow.jsonforms.validation.rules

import com.flow.jsonforms.core.schema.JsonSchemaProperty
import com.flow.jsonforms.validation.ValidationResult
import com.flow.jsonforms.validation.ValidationRule

/** Validates that required fields have a non-null, non-blank value. */
class RequiredRule : ValidationRule {

    override fun validate(
        value: Any?,
        property: JsonSchemaProperty,
        required: Boolean,
    ): ValidationResult {
        if (!required) return ValidationResult.Valid

        return when {
            value == null -> ValidationResult.Invalid("${property.title ?: "This field"} is required")
            value is String && value.isBlank() ->
                ValidationResult.Invalid("${property.title ?: "This field"} is required")
            else -> ValidationResult.Valid
        }
    }
}
