package com.flow.jsonforms.validation.rules

import com.flow.jsonforms.core.schema.JsonSchemaProperty
import com.flow.jsonforms.validation.ValidationResult
import com.flow.jsonforms.validation.ValidationRule

/** Validates that a value matches the expected JSON Schema type. */
class TypeRule : ValidationRule {

    override fun validate(
        value: Any?,
        property: JsonSchemaProperty,
        required: Boolean,
    ): ValidationResult {
        if (value == null) return ValidationResult.Valid // RequiredRule handles null checks

        val expectedType = property.type ?: return ValidationResult.Valid

        val isValid =
            when (expectedType) {
                "string" -> value is String
                "number" -> value is Number
                "integer" -> value is Int || value is Long
                "boolean" -> value is Boolean
                "object" -> value is Map<*, *>
                "array" -> value is List<*>
                else -> true
            }

        return if (isValid) {
            ValidationResult.Valid
        } else {
            ValidationResult.Invalid(
                "${property.title ?: "This field"} must be of type $expectedType"
            )
        }
    }
}
