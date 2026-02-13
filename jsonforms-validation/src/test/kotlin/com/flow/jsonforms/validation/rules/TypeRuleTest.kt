package com.flow.jsonforms.validation.rules

import com.flow.jsonforms.core.schema.JsonSchemaProperty
import com.flow.jsonforms.validation.ValidationResult
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import org.junit.jupiter.api.Test

class TypeRuleTest {

    private val rule = TypeRule()

    @Test
    fun `valid when value is null`() {
        val property = JsonSchemaProperty(type = "string")
        rule.validate(null, property, required = false) shouldBe ValidationResult.Valid
    }

    @Test
    fun `valid string type with string value`() {
        val property = JsonSchemaProperty(type = "string")
        rule.validate("hello", property, required = false) shouldBe ValidationResult.Valid
    }

    @Test
    fun `invalid string type with number value`() {
        val property = JsonSchemaProperty(type = "string")
        rule.validate(42, property, required = false)
            .shouldBeInstanceOf<ValidationResult.Invalid>()
    }

    @Test
    fun `valid number type with double value`() {
        val property = JsonSchemaProperty(type = "number")
        rule.validate(3.14, property, required = false) shouldBe ValidationResult.Valid
    }

    @Test
    fun `valid integer type with int value`() {
        val property = JsonSchemaProperty(type = "integer")
        rule.validate(42, property, required = false) shouldBe ValidationResult.Valid
    }

    @Test
    fun `invalid integer type with double value`() {
        val property = JsonSchemaProperty(type = "integer")
        rule.validate(3.14, property, required = false)
            .shouldBeInstanceOf<ValidationResult.Invalid>()
    }

    @Test
    fun `valid boolean type with boolean value`() {
        val property = JsonSchemaProperty(type = "boolean")
        rule.validate(true, property, required = false) shouldBe ValidationResult.Valid
    }

    @Test
    fun `valid when no type specified`() {
        val property = JsonSchemaProperty(type = null)
        rule.validate("anything", property, required = false) shouldBe ValidationResult.Valid
    }
}
