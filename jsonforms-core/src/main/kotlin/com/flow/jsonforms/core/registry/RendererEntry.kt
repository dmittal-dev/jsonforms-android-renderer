package com.flow.jsonforms.core.registry

import androidx.compose.runtime.Composable
import com.flow.jsonforms.core.schema.JsonSchemaProperty

/**
 * Properties passed to each renderer composable.
 *
 * @param key The property key/name in the schema.
 * @param property The schema property definition.
 * @param value The current value for this field.
 * @param errors Current validation errors for this field.
 * @param onChange Callback to update the field value.
 * @param required Whether this field is required.
 */
data class RendererProps(
    val key: String,
    val property: JsonSchemaProperty,
    val value: Any?,
    val errors: List<String>,
    val onChange: (Any?) -> Unit,
    val required: Boolean,
)

/**
 * A registry entry pairing a tester function with a renderer composable.
 *
 * @param tester Returns true if this renderer can handle the given property.
 * @param renderer The composable that renders the form field.
 */
data class RendererEntry(
    val tester: (JsonSchemaProperty) -> Boolean,
    val renderer: @Composable (RendererProps) -> Unit,
)
