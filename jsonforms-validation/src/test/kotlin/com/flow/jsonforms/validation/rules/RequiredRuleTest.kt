package com.flow.jsonforms.validation.rules

import com.flow.jsonforms.core.schema.JsonSchemaProperty
import com.flow.jsonforms.validation.ValidationResult
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import org.junit.jupiter.api.Test

class RequiredRuleTest {

    private val rule = RequiredRule()
    private val property = JsonSchemaProperty(type = "string", title = "Name")

    @Test
    fun `valid when not required and value is null`() {
        val result = rule.validate(null, property, required = false)
        result shouldBe ValidationResult.Valid
    }

    @Test
    fun `invalid when required and value is null`() {
        val result = rule.validate(null, property, required = true)
        result.shouldBeInstanceOf<ValidationResult.Invalid>()
    }

    @Test
    fun `invalid when required and value is blank string`() {
        val result = rule.validate("  ", property, required = true)
        result.shouldBeInstanceOf<ValidationResult.Invalid>()
    }

    @Test
    fun `valid when required and value is non-blank string`() {
        val result = rule.validate("John", property, required = true)
        result shouldBe ValidationResult.Valid
    }

    @Test
    fun `valid when required and value is non-null object`() {
        val result = rule.validate(42, property, required = true)
        result shouldBe ValidationResult.Valid
    }
}
