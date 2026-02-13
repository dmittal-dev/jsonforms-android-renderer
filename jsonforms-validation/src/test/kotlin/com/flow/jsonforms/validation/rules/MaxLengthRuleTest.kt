package com.flow.jsonforms.validation.rules

import com.flow.jsonforms.core.schema.JsonSchemaProperty
import com.flow.jsonforms.validation.ValidationResult
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import org.junit.jupiter.api.Test

class MaxLengthRuleTest {

    private val rule = MaxLengthRule()

    @Test
    fun `valid when no maxLength specified`() {
        val property = JsonSchemaProperty(type = "string")
        rule.validate("anything", property, required = false) shouldBe ValidationResult.Valid
    }

    @Test
    fun `valid when value is null`() {
        val property = JsonSchemaProperty(type = "string", maxLength = 5)
        rule.validate(null, property, required = false) shouldBe ValidationResult.Valid
    }

    @Test
    fun `valid when string is within max length`() {
        val property = JsonSchemaProperty(type = "string", maxLength = 5)
        rule.validate("abc", property, required = false) shouldBe ValidationResult.Valid
    }

    @Test
    fun `valid when string is exactly max length`() {
        val property = JsonSchemaProperty(type = "string", maxLength = 5)
        rule.validate("abcde", property, required = false) shouldBe ValidationResult.Valid
    }

    @Test
    fun `invalid when string exceeds max length`() {
        val property = JsonSchemaProperty(type = "string", maxLength = 5, title = "Code")
        val result = rule.validate("abcdef", property, required = false)
        result.shouldBeInstanceOf<ValidationResult.Invalid>()
    }
}
