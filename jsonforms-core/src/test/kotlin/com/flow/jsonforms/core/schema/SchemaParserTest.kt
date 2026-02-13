package com.flow.jsonforms.core.schema

import io.kotest.matchers.collections.shouldContainExactly
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

class SchemaParserTest {

    @Test
    fun `parse simple schema with string properties`() {
        val json =
            """
            {
                "type": "object",
                "title": "Test Form",
                "properties": {
                    "name": {
                        "type": "string",
                        "title": "Name",
                        "minLength": 2
                    }
                },
                "required": ["name"]
            }
        """
                .trimIndent()

        val schema = SchemaParser.parse(json)

        schema.type shouldBe "object"
        schema.title shouldBe "Test Form"
        schema.required.shouldNotBeNull().shouldContainExactly("name")

        val nameProperty = schema.properties?.get("name")
        nameProperty.shouldNotBeNull()
        nameProperty.type shouldBe "string"
        nameProperty.title shouldBe "Name"
        nameProperty.minLength shouldBe 2
    }

    @Test
    fun `parse schema with enum property`() {
        val json =
            """
            {
                "type": "object",
                "properties": {
                    "role": {
                        "type": "string",
                        "title": "Role",
                        "enum": ["Admin", "User", "Guest"]
                    }
                }
            }
        """
                .trimIndent()

        val schema = SchemaParser.parse(json)
        val roleProperty = schema.properties?.get("role")

        roleProperty.shouldNotBeNull()
        roleProperty.enumValues.shouldNotBeNull().shouldContainExactly("Admin", "User", "Guest")
    }

    @Test
    fun `parse schema with multiple property types`() {
        val json =
            """
            {
                "type": "object",
                "properties": {
                    "name": { "type": "string", "title": "Name" },
                    "age": { "type": "integer", "title": "Age" },
                    "score": { "type": "number", "title": "Score" },
                    "active": { "type": "boolean", "title": "Active" }
                }
            }
        """
                .trimIndent()

        val schema = SchemaParser.parse(json)
        val props = schema.properties.shouldNotBeNull()

        props["name"]?.type shouldBe "string"
        props["age"]?.type shouldBe "integer"
        props["score"]?.type shouldBe "number"
        props["active"]?.type shouldBe "boolean"
    }

    @Test
    fun `parse schema with pattern and maxLength`() {
        val json =
            """
            {
                "type": "object",
                "properties": {
                    "email": {
                        "type": "string",
                        "title": "Email",
                        "pattern": "[a-z]+@[a-z]+\\.[a-z]+",
                        "maxLength": 100
                    }
                }
            }
        """
                .trimIndent()

        val schema = SchemaParser.parse(json)
        val emailProperty = schema.properties?.get("email")

        emailProperty.shouldNotBeNull()
        emailProperty.pattern shouldBe "[a-z]+@[a-z]+\\.[a-z]+"
        emailProperty.maxLength shouldBe 100
    }

    @Test
    fun `parse schema ignores unknown keys`() {
        val json =
            """
            {
                "type": "object",
                "customField": "should be ignored",
                "properties": {
                    "name": { "type": "string" }
                }
            }
        """
                .trimIndent()

        val schema = SchemaParser.parse(json)
        schema.type shouldBe "object"
        schema.properties?.size shouldBe 1
    }
}
