package com.flow.jsonforms.core.schema

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Root JSON Schema Draft 7 representation. */
@Serializable
data class JsonSchema(
    val type: String? = null,
    val title: String? = null,
    val description: String? = null,
    val properties: Map<String, JsonSchemaProperty>? = null,
    val required: List<String>? = null,
    @SerialName("\$schema") val schema: String? = null,
    @SerialName("\$id") val id: String? = null,
)

/** Represents a single property within a JSON Schema. */
@Serializable
data class JsonSchemaProperty(
    val type: String? = null,
    val title: String? = null,
    val description: String? = null,
    @SerialName("enum") val enumValues: List<String>? = null,
    val minLength: Int? = null,
    val maxLength: Int? = null,
    val pattern: String? = null,
    val minimum: Double? = null,
    val maximum: Double? = null,
    val format: String? = null,
    val default: JsonElement? = null,
    val properties: Map<String, JsonSchemaProperty>? = null,
    val items: JsonSchemaProperty? = null,
    val required: List<String>? = null,
)
