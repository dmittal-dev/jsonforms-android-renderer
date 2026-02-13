package com.flow.jsonforms.core.model

import com.flow.jsonforms.core.schema.JsonSchemaProperty

/**
 * A resolved control element representing a single form field.
 *
 * @param key The property key/name in the schema.
 * @param property The schema property definition.
 * @param required Whether this field is required.
 */
data class ControlElement(
    val key: String,
    val property: JsonSchemaProperty,
    val required: Boolean,
)
