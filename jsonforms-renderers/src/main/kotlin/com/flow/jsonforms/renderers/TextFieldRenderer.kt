package com.flow.jsonforms.renderers

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.flow.jsonforms.core.registry.RendererProps

/** Renders a string field as a Material3 [OutlinedTextField]. */
@Composable
fun TextFieldRenderer(props: RendererProps) {
    val currentValue = props.value as? String ?: ""
    val hasErrors = props.errors.isNotEmpty()

    OutlinedTextField(
        value = currentValue,
        onValueChange = { props.onChange(it) },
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
        singleLine = true,
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
    )
}
