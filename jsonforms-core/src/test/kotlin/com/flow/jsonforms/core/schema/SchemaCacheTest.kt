package com.flow.jsonforms.core.schema

import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Test

class SchemaCacheTest {

    @AfterEach
    fun tearDown() {
        SchemaCache.clear()
    }

    @Test
    fun `getOrParse caches parsed schema`() {
        val json =
            """
            {
                "type": "object",
                "properties": {
                    "name": { "type": "string" }
                }
            }
        """
                .trimIndent()

        val first = SchemaCache.getOrParse(json)
        val second = SchemaCache.getOrParse(json)

        // Same instance from cache
        (first === second) shouldBe true
        SchemaCache.size() shouldBe 1
    }

    @Test
    fun `different schemas produce different cache entries`() {
        val json1 = """{ "type": "object", "properties": { "a": { "type": "string" } } }"""
        val json2 = """{ "type": "object", "properties": { "b": { "type": "number" } } }"""

        SchemaCache.getOrParse(json1)
        SchemaCache.getOrParse(json2)

        SchemaCache.size() shouldBe 2
    }

    @Test
    fun `clear removes all cached entries`() {
        val json = """{ "type": "object", "properties": { "a": { "type": "string" } } }"""
        SchemaCache.getOrParse(json)

        SchemaCache.size() shouldBe 1
        SchemaCache.clear()
        SchemaCache.size() shouldBe 0
    }
}
