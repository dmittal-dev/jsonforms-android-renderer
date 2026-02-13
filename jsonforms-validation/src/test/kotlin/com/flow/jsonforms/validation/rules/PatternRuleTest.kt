package com.flow.jsonforms.validation.rules

import com.flow.jsonforms.core.schema.JsonSchemaProperty
import com.flow.jsonforms.validation.ValidationResult
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import org.junit.jupiter.api.Test

class PatternRuleTest {

    private val rule = PatternRule()

    @Test
    fun `valid when no pattern specified`() {
        val property = JsonSchemaProperty(type = "string")
        rule.validate("anything", property, required = false) shouldBe ValidationResult.Valid
    }

    @Test
    fun `valid when value is null`() {
        val property = JsonSchemaProperty(type = "string", pattern = "[a-z]+")
        rule.validate(null, property, required = false) shouldBe ValidationResult.Valid
    }

    @Test
    fun `valid when value is empty string`() {
        val property = JsonSchemaProperty(type = "string", pattern = "[a-z]+")
        rule.validate("", property, required = false) shouldBe ValidationResult.Valid
    }

    @Test
    fun `valid when value matches pattern`() {
        val property = JsonSchemaProperty(type = "string", pattern = "[a-z]+@[a-z]+\\.[a-z]+")
        rule.validate("test@example.com", property, required = false) shouldBe
            ValidationResult.Valid
    }

    @Test
    fun `invalid when value does not match pattern`() {
        val property =
            JsonSchemaProperty(
                type = "string",
                pattern = "^[a-z]+@[a-z]+\\.[a-z]+$",
                title = "Email",
            )
        val result = rule.validate("not-an-email", property, required = false)
        result.shouldBeInstanceOf<ValidationResult.Invalid>()
    }

    @Test
    fun `valid when pattern is invalid regex`() {
        val property = JsonSchemaProperty(type = "string", pattern = "[invalid")
        rule.validate("test", property, required = false) shouldBe ValidationResult.Valid
    }
}
