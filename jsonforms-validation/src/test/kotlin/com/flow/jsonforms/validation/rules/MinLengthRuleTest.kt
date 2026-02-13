package com.flow.jsonforms.validation.rules

import com.flow.jsonforms.core.schema.JsonSchemaProperty
import com.flow.jsonforms.validation.ValidationResult
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import org.junit.jupiter.api.Test

class MinLengthRuleTest {

    private val rule = MinLengthRule()

    @Test
    fun `valid when no minLength specified`() {
        val property = JsonSchemaProperty(type = "string")
        rule.validate("a", property, required = false) shouldBe ValidationResult.Valid
    }

    @Test
    fun `valid when value is null`() {
        val property = JsonSchemaProperty(type = "string", minLength = 2)
        rule.validate(null, property, required = false) shouldBe ValidationResult.Valid
    }

    @Test
    fun `valid when string meets minimum length`() {
        val property = JsonSchemaProperty(type = "string", minLength = 2)
        rule.validate("ab", property, required = false) shouldBe ValidationResult.Valid
    }

    @Test
    fun `valid when string exceeds minimum length`() {
        val property = JsonSchemaProperty(type = "string", minLength = 2)
        rule.validate("abc", property, required = false) shouldBe ValidationResult.Valid
    }

    @Test
    fun `invalid when string is shorter than minimum`() {
        val property = JsonSchemaProperty(type = "string", minLength = 3, title = "Username")
        val result = rule.validate("ab", property, required = false)
        result.shouldBeInstanceOf<ValidationResult.Invalid>()
    }
}
