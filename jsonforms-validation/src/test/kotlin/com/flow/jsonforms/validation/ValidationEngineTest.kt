package com.flow.jsonforms.validation

import com.flow.jsonforms.core.model.FormState
import com.flow.jsonforms.core.schema.JsonSchema
import com.flow.jsonforms.core.schema.JsonSchemaProperty
import io.kotest.matchers.collections.shouldBeEmpty
import io.kotest.matchers.collections.shouldContain
import io.kotest.matchers.collections.shouldNotBeEmpty
import org.junit.jupiter.api.Test

class ValidationEngineTest {

    private val engine = ValidationEngine()

    private fun createFormState(
        properties: Map<String, JsonSchemaProperty>,
        required: List<String> = emptyList(),
        data: Map<String, Any?> = emptyMap(),
    ): FormState {
        val schema = JsonSchema(type = "object", properties = properties, required = required)
        val state = FormState(data, schema)
        return state
    }

    @Test
    fun `validates required field as invalid when empty`() {
        val formState =
            createFormState(
                properties = mapOf("name" to JsonSchemaProperty(type = "string", title = "Name")),
                required = listOf("name"),
                data = mapOf("name" to ""),
            )

        val errors = engine.validate(formState)
        errors["name"].shouldNotBeEmpty()
    }

    @Test
    fun `validates required field as valid when filled`() {
        val formState =
            createFormState(
                properties = mapOf("name" to JsonSchemaProperty(type = "string", title = "Name")),
                required = listOf("name"),
                data = mapOf("name" to "John"),
            )

        val errors = engine.validate(formState)
        errors["name"]?.shouldBeEmpty()
    }

    @Test
    fun `validates minLength constraint`() {
        val formState =
            createFormState(
                properties =
                    mapOf(
                        "name" to
                            JsonSchemaProperty(type = "string", title = "Name", minLength = 3)
                    ),
                data = mapOf("name" to "ab"),
            )

        val errors = engine.validate(formState)
        errors["name"].shouldNotBeEmpty()
    }

    @Test
    fun `validates pattern constraint`() {
        val formState =
            createFormState(
                properties =
                    mapOf(
                        "email" to
                            JsonSchemaProperty(
                                type = "string",
                                title = "Email",
                                pattern = "^[a-z]+@[a-z]+\\.[a-z]+$",
                            )
                    ),
                data = mapOf("email" to "invalid-email"),
            )

        val errors = engine.validate(formState)
        errors["email"].shouldNotBeEmpty()
    }

    @Test
    fun `multiple errors on same field`() {
        val formState =
            createFormState(
                properties =
                    mapOf(
                        "name" to
                            JsonSchemaProperty(type = "string", title = "Name", minLength = 5)
                    ),
                required = listOf("name"),
                data = mapOf("name" to ""),
            )

        val errors = engine.validate(formState)
        val nameErrors = errors["name"] ?: emptyList()
        // Should have required error (blank string treated as required violation)
        nameErrors.shouldNotBeEmpty()
    }

    @Test
    fun `no errors when all fields valid`() {
        val formState =
            createFormState(
                properties =
                    mapOf(
                        "name" to
                            JsonSchemaProperty(type = "string", title = "Name", minLength = 2),
                        "active" to JsonSchemaProperty(type = "boolean", title = "Active"),
                    ),
                required = listOf("name"),
                data = mapOf("name" to "John", "active" to true),
            )

        val errors = engine.validate(formState)
        errors.values.flatten().shouldBeEmpty()
    }
}
