package com.flow.jsonforms.validation

import com.flow.jsonforms.core.schema.JsonSchemaProperty

/** Interface for a single validation rule. */
interface ValidationRule {

    /**
     * Validates a value against a schema property.
     *
     * @param value The current field value.
     * @param property The schema property definition.
     * @param required Whether the field is required.
     * @return [ValidationResult.Valid] or [ValidationResult.Invalid] with an error message.
     */
    fun validate(value: Any?, property: JsonSchemaProperty, required: Boolean): ValidationResult
}
