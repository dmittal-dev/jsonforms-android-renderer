package com.flow.jsonforms.core.schema

import java.security.MessageDigest
import java.util.concurrent.ConcurrentHashMap

/**
 * Caches parsed [JsonSchema] instances keyed by SHA-256 hash of the schema string. Ensures each
 * unique schema is parsed only once.
 */
object SchemaCache {

    private val cache = ConcurrentHashMap<String, JsonSchema>()

    /**
     * Retrieves a cached [JsonSchema] or parses and caches it.
     *
     * @param jsonString The JSON Schema string.
     * @return The parsed [JsonSchema].
     */
    fun getOrParse(jsonString: String): JsonSchema {
        val key = sha256(jsonString)
        return cache.getOrPut(key) { SchemaParser.parse(jsonString) }
    }

    /** Clears the entire schema cache. */
    fun clear() {
        cache.clear()
    }

    /** Returns the number of cached schemas. */
    fun size(): Int = cache.size

    private fun sha256(input: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hashBytes = digest.digest(input.toByteArray(Charsets.UTF_8))
        return hashBytes.joinToString("") { "%02x".format(it) }
    }
}
