package com.flow.jsonforms.validation

import com.flow.jsonforms.core.model.FormState
import com.flow.jsonforms.validation.rules.MaxLengthRule
import com.flow.jsonforms.validation.rules.MinLengthRule
import com.flow.jsonforms.validation.rules.PatternRule
import com.flow.jsonforms.validation.rules.RequiredRule
import com.flow.jsonforms.validation.rules.TypeRule
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.map

/** Mode for triggering validation. */
sealed class ValidationMode {
    /** Validate on every change. */
    data object Immediate : ValidationMode()

    /**
     * Validate after a debounce period.
     *
     * @param milliseconds Debounce delay in milliseconds.
     */
    data class Debounced(val milliseconds: Long = 300) : ValidationMode()
}

/** How validation errors are displayed. */
enum class ErrorDisplayStyle {
    /** Errors shown inline below each field. */
    Inline,

    /** Errors shown in a summary section. */
    Summary,
}

/**
 * Runs validation rules against form state and produces error maps.
 *
 * @param rules The list of validation rules to apply. Defaults to all built-in rules.
 */
class ValidationEngine(
    private val rules: List<ValidationRule> =
        listOf(RequiredRule(), TypeRule(), MinLengthRule(), MaxLengthRule(), PatternRule())
) {

    /**
     * Validates all fields in the form state synchronously.
     *
     * @param formState The current form state.
     * @return Map of field keys to their error messages.
     */
    fun validate(formState: FormState): Map<String, List<String>> {
        val controls = formState.resolveControls()
        val data = formState.data.value

        return controls.associate { control ->
            val value = data[control.key]
            val errors =
                rules
                    .map { rule -> rule.validate(value, control.property, control.required) }
                    .filterIsInstance<ValidationResult.Invalid>()
                    .map { it.message }
            control.key to errors
        }
    }

    /**
     * Creates a Flow that emits validation results, optionally debounced.
     *
     * @param formState The form state to observe.
     * @param mode The validation triggering mode.
     * @return Flow emitting error maps.
     */
    @OptIn(FlowPreview::class)
    fun observeValidation(
        formState: FormState,
        mode: ValidationMode = ValidationMode.Debounced(),
    ): Flow<Map<String, List<String>>> {
        val dataFlow = formState.data

        val debouncedFlow =
            when (mode) {
                is ValidationMode.Immediate -> dataFlow
                is ValidationMode.Debounced -> dataFlow.debounce(mode.milliseconds)
            }

        return debouncedFlow.map { validate(formState) }
    }
}
