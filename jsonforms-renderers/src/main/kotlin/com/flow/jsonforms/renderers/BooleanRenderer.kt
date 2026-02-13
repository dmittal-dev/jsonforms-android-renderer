package com.flow.jsonforms.renderers

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.flow.jsonforms.core.registry.RendererProps

/** Renders a boolean field as a Material3 [Switch] with a label. */
@Composable
fun BooleanRenderer(props: RendererProps) {
    val currentValue = props.value as? Boolean ?: false

    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text =
                buildString {
                    append(props.property.title ?: props.key)
                    if (props.required) append(" *")
                },
            style = MaterialTheme.typography.bodyLarge,
        )
        Switch(
            checked = currentValue,
            onCheckedChange = { props.onChange(it) },
        )
    }
}
