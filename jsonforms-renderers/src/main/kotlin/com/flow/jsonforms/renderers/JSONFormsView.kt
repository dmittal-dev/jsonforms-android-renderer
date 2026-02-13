package com.flow.jsonforms.renderers

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.flow.jsonforms.core.model.FormState
import com.flow.jsonforms.core.registry.DefaultRendererRegistry
import com.flow.jsonforms.core.registry.RendererProps
import com.flow.jsonforms.core.registry.RendererRegistry
import com.flow.jsonforms.core.schema.SchemaCache
import com.flow.jsonforms.validation.ErrorDisplayStyle
import com.flow.jsonforms.validation.ValidationEngine
import com.flow.jsonforms.validation.ValidationMode

/**
 * Main entry point composable for rendering a JSON Schema form.
 *
 * @param schema The JSON Schema Draft 7 string.
 * @param data Mutable state holding form data as key-value pairs.
 * @param modifier Modifier for the form container.
 * @param rendererRegistry Registry of renderers. Defaults to [defaultRendererRegistry].
 * @param validationMode When to trigger validation. Defaults to debounced (300ms).
 * @param errorDisplayStyle How to display errors. Defaults to inline.
 */
@Composable
fun JSONFormsView(
    schema: String,
    data: MutableState<Map<String, Any?>>,
    modifier: Modifier = Modifier,
    rendererRegistry: RendererRegistry = remember { defaultRendererRegistry() },
    validationMode: ValidationMode = ValidationMode.Debounced(300),
    errorDisplayStyle: ErrorDisplayStyle = ErrorDisplayStyle.Inline,
) {
    val parsedSchema = remember(schema) { SchemaCache.getOrParse(schema) }
    val formState = remember(parsedSchema) { FormState(data.value, parsedSchema) }
    val validationEngine = remember { ValidationEngine() }

    val formData by formState.data.collectAsState()
    val formErrors by formState.errors.collectAsState()

    // Sync form data changes back to the mutable state
    LaunchedEffect(formData) { data.value = formData }

    // Observe validation
    LaunchedEffect(formState, validationMode) {
        validationEngine.observeValidation(formState, validationMode).collect { errors ->
            formState.setErrors(errors)
        }
    }

    val controls = remember(parsedSchema) { formState.resolveControls() }

    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        controls.forEach { control ->
            val renderer = rendererRegistry.findRenderer(control.property)
            if (renderer != null) {
                val props =
                    RendererProps(
                        key = control.key,
                        property = control.property,
                        value = formData[control.key],
                        errors =
                            if (errorDisplayStyle == ErrorDisplayStyle.Inline) {
                                formErrors[control.key] ?: emptyList()
                            } else {
                                emptyList()
                            },
                        onChange = { newValue -> formState.updateField(control.key, newValue) },
                        required = control.required,
                    )
                renderer(props)
            } else {
                Text(
                    text = "No renderer for: ${control.key} (type: ${control.property.type})",
                    modifier = Modifier.padding(vertical = 4.dp),
                )
            }
        }

        // Summary error display
        if (errorDisplayStyle == ErrorDisplayStyle.Summary) {
            val allErrors = formErrors.flatMap { (key, errors) -> errors.map { "$key: $it" } }
            if (allErrors.isNotEmpty()) {
                Column(modifier = Modifier.padding(top = 16.dp)) {
                    allErrors.forEach { error ->
                        Text(
                            text = error,
                            color = androidx.compose.material3.MaterialTheme.colorScheme.error,
                        )
                    }
                }
            }
        }
    }
}

/** Creates a [DefaultRendererRegistry] pre-populated with all built-in renderers. */
fun defaultRendererRegistry(): RendererRegistry {
    return DefaultRendererRegistry().apply {
        // Enum renderer (must be before string to match enum strings first)
        register(
            tester = { it.type == "string" && it.enumValues != null },
            renderer = { props -> EnumRenderer(props) },
        )
        // String renderer
        register(
            tester = { it.type == "string" },
            renderer = { props -> TextFieldRenderer(props) },
        )
        // Boolean renderer
        register(
            tester = { it.type == "boolean" },
            renderer = { props -> BooleanRenderer(props) },
        )
        // Number renderer
        register(
            tester = { it.type == "number" },
            renderer = { props -> NumberRenderer(props) },
        )
        // Integer renderer
        register(
            tester = { it.type == "integer" },
            renderer = { props -> NumberRenderer(props) },
        )
    }
}
