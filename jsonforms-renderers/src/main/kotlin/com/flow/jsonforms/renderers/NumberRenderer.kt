package com.flow.jsonforms.renderers

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.flow.jsonforms.core.registry.RendererProps

/** Renders a number/integer field as a Material3 [OutlinedTextField] with numeric keyboard. */
@Composable
fun NumberRenderer(props: RendererProps) {
    val isInteger = props.property.type == "integer"
    val currentValue = props.value?.toString() ?: ""
    val hasErrors = props.errors.isNotEmpty()
    var textValue by remember(currentValue) { mutableStateOf(currentValue) }

    OutlinedTextField(
        value = textValue,
        onValueChange = { newText ->
            textValue = newText
            val parsed =
                if (isInteger) {
                    newText.toIntOrNull()
                } else {
                    newText.toDoubleOrNull()
                }
            // Only propagate valid numbers, keep text for editing
            if (parsed != null || newText.isEmpty()) {
                props.onChange(parsed)
            }
        },
        label = {
            Text(
                buildString {
                    append(props.property.title ?: props.key)
                    if (props.required) append(" *")
                }
            )
        },
        placeholder =
            props.property.description?.let { desc -> { Text(desc) } },
        isError = hasErrors,
        supportingText =
            if (hasErrors) {
                { Text(props.errors.first(), color = MaterialTheme.colorScheme.error) }
            } else {
                null
            },
        keyboardOptions =
            KeyboardOptions(
                keyboardType = if (isInteger) KeyboardType.Number else KeyboardType.Decimal
            ),
        singleLine = true,
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
    )
}
