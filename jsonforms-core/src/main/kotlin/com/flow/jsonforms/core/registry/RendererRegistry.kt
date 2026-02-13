package com.flow.jsonforms.core.registry

import androidx.compose.runtime.Composable
import com.flow.jsonforms.core.schema.JsonSchemaProperty

/** Registry for mapping JSON Schema properties to Compose renderers. */
interface RendererRegistry {

    /**
     * Registers a new renderer with a tester function.
     *
     * @param tester Function that determines if this renderer handles the given property.
     * @param renderer The composable renderer function.
     */
    fun register(
        tester: (JsonSchemaProperty) -> Boolean,
        renderer: @Composable (RendererProps) -> Unit,
    )

    /**
     * Finds the first matching renderer for the given property.
     *
     * @param property The JSON Schema property to find a renderer for.
     * @return The matching renderer composable, or null if none found.
     */
    fun findRenderer(property: JsonSchemaProperty): (@Composable (RendererProps) -> Unit)?
}

/** Default implementation of [RendererRegistry] backed by an ordered list. */
class DefaultRendererRegistry : RendererRegistry {

    private val entries = mutableListOf<RendererEntry>()

    override fun register(
        tester: (JsonSchemaProperty) -> Boolean,
        renderer: @Composable (RendererProps) -> Unit,
    ) {
        entries.add(RendererEntry(tester, renderer))
    }

    override fun findRenderer(
        property: JsonSchemaProperty
    ): (@Composable (RendererProps) -> Unit)? {
        return entries.firstOrNull { it.tester(property) }?.renderer
    }
}
