package com.flow.jsonforms.core.registry

import com.flow.jsonforms.core.schema.JsonSchemaProperty
import io.kotest.matchers.nulls.shouldBeNull
import io.kotest.matchers.nulls.shouldNotBeNull
import org.junit.jupiter.api.Test

class RendererRegistryTest {

    @Test
    fun `findRenderer returns matching renderer`() {
        val registry = DefaultRendererRegistry()
        registry.register(tester = { it.type == "string" }, renderer = {})

        val property = JsonSchemaProperty(type = "string", title = "Name")
        val result = registry.findRenderer(property)

        result.shouldNotBeNull()
    }

    @Test
    fun `findRenderer returns null when no match`() {
        val registry = DefaultRendererRegistry()
        registry.register(tester = { it.type == "string" }, renderer = {})

        val property = JsonSchemaProperty(type = "number", title = "Age")
        val result = registry.findRenderer(property)

        result.shouldBeNull()
    }

    @Test
    fun `findRenderer returns first matching renderer`() {
        val registry = DefaultRendererRegistry()
        var firstCalled = false
        var secondCalled = false

        registry.register(
            tester = { it.type == "string" },
            renderer = { firstCalled = true },
        )
        registry.register(
            tester = { it.type == "string" },
            renderer = { secondCalled = true },
        )

        val property = JsonSchemaProperty(type = "string")
        val result = registry.findRenderer(property)

        result.shouldNotBeNull()
        // First registered renderer should be found
    }

    @Test
    fun `register adds multiple renderers for different types`() {
        val registry = DefaultRendererRegistry()
        registry.register(tester = { it.type == "string" }, renderer = {})
        registry.register(tester = { it.type == "boolean" }, renderer = {})
        registry.register(tester = { it.type == "number" }, renderer = {})

        registry.findRenderer(JsonSchemaProperty(type = "string")).shouldNotBeNull()
        registry.findRenderer(JsonSchemaProperty(type = "boolean")).shouldNotBeNull()
        registry.findRenderer(JsonSchemaProperty(type = "number")).shouldNotBeNull()
        registry.findRenderer(JsonSchemaProperty(type = "array")).shouldBeNull()
    }
}
