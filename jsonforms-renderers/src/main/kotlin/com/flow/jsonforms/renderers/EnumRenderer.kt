package com.flow.jsonforms.renderers

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.flow.jsonforms.core.registry.RendererProps

/** Renders an enum field as a Material3 [ExposedDropdownMenuBox]. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EnumRenderer(props: RendererProps) {
    val options = props.property.enumValues ?: return
    val currentValue = props.value as? String ?: ""
    val hasErrors = props.errors.isNotEmpty()
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
    ) {
        OutlinedTextField(
            value = currentValue,
            onValueChange = {},
            readOnly = true,
            label = {
                Text(
                    buildString {
                        append(props.property.title ?: props.key)
                        if (props.required) append(" *")
                    }
                )
            },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            isError = hasErrors,
            supportingText =
                if (hasErrors) {
                    { Text(props.errors.first(), color = MaterialTheme.colorScheme.error) }
                } else {
                    null
                },
            modifier = Modifier.menuAnchor().fillMaxWidth(),
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        props.onChange(option)
                        expanded = false
                    },
                )
            }
        }
    }
}
