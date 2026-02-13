# JSONForms Android Renderer

A pure Jetpack Compose library for rendering dynamic forms from JSON Schema Draft 7. Build forms that adapt automatically using Material 3 design — no manual layout code required.

## Features

- **Schema-Driven Forms**: Define forms using JSON Schema Draft 7
- **Pure Jetpack Compose**: Material 3 controls that follow Android design guidelines
- **Type-Safe**: Protocol-based extensibility with custom renderers
- **Validated**: Built-in validation engine with debouncing via Kotlin Coroutines Flow
- **Zero Dependencies**: Only AndroidX, Compose, and kotlinx-serialization
- **Well-Tested**: Comprehensive test coverage with JUnit 5 and Kotest
- **Cached**: Parse-once schema caching with SHA-256 content hashing

## Installation

Add this package to your project using Gradle:

```kotlin
// settings.gradle.kts
dependencyResolutionManagement {
    repositories {
        maven { url = uri("https://maven.pkg.github.com/life-in-flow/jsonforms-android-renderer") }
    }
}

// build.gradle.kts
dependencies {
    implementation("com.flow.jsonforms:jsonforms-core:1.0.0")
    implementation("com.flow.jsonforms:jsonforms-renderers:1.0.0")
    implementation("com.flow.jsonforms:jsonforms-validation:1.0.0")
}
```

## Quick Start

```kotlin
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.flow.jsonforms.renderers.JSONFormsView
import com.flow.jsonforms.validation.ValidationMode

@Composable
fun ContactForm() {
    val formData = remember { mutableStateOf<Map<String, Any?>>(emptyMap()) }

    val schema = """
    {
        "type": "object",
        "properties": {
            "name": {
                "type": "string",
                "title": "Name",
                "minLength": 2
            },
            "email": {
                "type": "string",
                "title": "Email",
                "pattern": "[A-Z0-9a-z._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,64}"
            },
            "subscribe": {
                "type": "boolean",
                "title": "Subscribe to newsletter"
            }
        },
        "required": ["name", "email"]
    }
    """

    JSONFormsView(
        schema = schema,
        data = formData,
        validationMode = ValidationMode.Debounced(milliseconds = 300),
    )
}
```

## Architecture

### Multi-Module Design

| Module | Description |
|---|---|
| `jsonforms-core` | Schema parsing, renderer registry, form state management |
| `jsonforms-renderers` | Pre-built Material 3 Compose renderers |
| `jsonforms-validation` | Validation rules and engine with Flow-based debouncing |

### Default Renderers

| Renderer | Schema Type | Compose Component |
|---|---|---|
| `TextFieldRenderer` | `string` | `OutlinedTextField` |
| `BooleanRenderer` | `boolean` | `Switch` |
| `EnumRenderer` | `string` + `enum` | `ExposedDropdownMenuBox` |
| `NumberRenderer` | `number` / `integer` | `OutlinedTextField` with numeric keyboard |

### Validation Rules

| Rule | Description |
|---|---|
| `RequiredRule` | Validates required fields are non-null and non-blank |
| `TypeRule` | Validates values match JSON Schema types |
| `MinLengthRule` | Validates minimum string length |
| `MaxLengthRule` | Validates maximum string length |
| `PatternRule` | Validates regex patterns |

### Custom Renderers

Register custom renderers via the `RendererRegistry`:

```kotlin
val registry = defaultRendererRegistry().apply {
    register(
        tester = { it.type == "string" && it.format == "date" },
        renderer = { props -> MyDatePickerRenderer(props) }
    )
}

JSONFormsView(
    schema = schema,
    data = formData,
    rendererRegistry = registry,
)
```

## Performance

- **< 100ms** render time for 20-field forms
- Parse-once caching with SHA-256 content hashing
- O(1) renderer lookup via type-based registry
- Debounced validation to minimize recompositions

## Testing

Run tests using Gradle:

```bash
./gradlew test
```

## Example App

Check out the demo app in `example-app/` with:

- Contact forms with validation
- User registration with required fields and enums
- Settings forms with pickers and toggles
- All supported field types

Run it:

```bash
./gradlew :example-app:installDebug
```

## Requirements

- Kotlin 1.9.20+
- Android API 24+ (minSdk)
- Jetpack Compose BOM 2024.04.01+
- AGP 8.7.0+

## Project Status

**Current Version: 1.0.0-alpha**

### Implemented

- JSON Schema Draft 7 parsing
- Basic field renderers (text, number, boolean, enum)
- Validation engine with 5 rules
- Schema caching with SHA-256 hashing
- Debounced validation via Coroutines Flow
- Custom renderer registration

### Coming Soon

- More field renderers (date picker, slider, array)
- Layout renderers (vertical/horizontal grouping)
- UI Schema support
- Remote schema loading
- Nested object support

## License

TBD

## Contributing

This library follows the [Kotlin coding conventions](https://kotlinlang.org/docs/coding-conventions.html) and maintains zero external dependencies beyond AndroidX and kotlinx-serialization.
