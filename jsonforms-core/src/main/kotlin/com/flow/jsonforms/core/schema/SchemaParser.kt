package com.flow.jsonforms.core.schema

import kotlinx.serialization.json.Json

/** Parses JSON Schema Draft 7 strings into [JsonSchema] objects. */
object SchemaParser {

    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        coerceInputValues = true
    }

    /**
     * Parses a JSON Schema string into a [JsonSchema] object.
     *
     * @param jsonString The JSON Schema Draft 7 string to parse.
     * @return The parsed [JsonSchema].
     * @throws kotlinx.serialization.SerializationException if the JSON is malformed.
     */
    fun parse(jsonString: String): JsonSchema {
        return json.decodeFromString<JsonSchema>(jsonString)
    }
}
