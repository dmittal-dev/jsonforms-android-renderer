package com.flow.jsonforms.core.model

import com.flow.jsonforms.core.schema.JsonSchema
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Holds the mutable state of a form, including field values and validation errors.
 *
 * @param initialData Initial form data as key-value pairs.
 * @param schema The parsed JSON Schema backing this form.
 */
class FormState(
    initialData: Map<String, Any?> = emptyMap(),
    val schema: JsonSchema,
) {

    private val _data = MutableStateFlow(initialData.toMutableMap() as Map<String, Any?>)

    /** Observable form data. */
    val data: StateFlow<Map<String, Any?>> = _data.asStateFlow()

    private val _errors = MutableStateFlow<Map<String, List<String>>>(emptyMap())

    /** Observable validation errors keyed by field name. */
    val errors: StateFlow<Map<String, List<String>>> = _errors.asStateFlow()

    /**
     * Updates the value for a given field.
     *
     * @param key The field key.
     * @param value The new value.
     */
    fun updateField(key: String, value: Any?) {
        _data.update { current -> current.toMutableMap().apply { this[key] = value } }
    }

    /**
     * Sets the validation errors.
     *
     * @param errors Map of field keys to error messages.
     */
    fun setErrors(errors: Map<String, List<String>>) {
        _errors.value = errors
    }

    /** Returns the current value for a field. */
    fun getValue(key: String): Any? = _data.value[key]

    /** Returns the current errors for a field. */
    fun getErrors(key: String): List<String> = _errors.value[key] ?: emptyList()

    /** Returns all resolved [ControlElement]s from the schema. */
    fun resolveControls(): List<ControlElement> {
        val properties = schema.properties ?: return emptyList()
        val requiredFields = schema.required ?: emptyList()
        return properties.map { (key, property) ->
            ControlElement(key = key, property = property, required = key in requiredFields)
        }
    }
}
