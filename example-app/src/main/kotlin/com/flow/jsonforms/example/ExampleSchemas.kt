package com.flow.jsonforms.example

/** Sample JSON Schema strings for demonstrating the library. */
object ExampleSchemas {

    val contactForm =
        """
        {
            "type": "object",
            "title": "Contact Form",
            "properties": {
                "name": {
                    "type": "string",
                    "title": "Full Name",
                    "minLength": 2,
                    "description": "Enter your full name"
                },
                "email": {
                    "type": "string",
                    "title": "Email",
                    "pattern": "[A-Z0-9a-z._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,64}",
                    "description": "Enter your email address"
                },
                "phone": {
                    "type": "string",
                    "title": "Phone Number",
                    "description": "Optional phone number"
                },
                "subscribe": {
                    "type": "boolean",
                    "title": "Subscribe to newsletter"
                }
            },
            "required": ["name", "email"]
        }
    """
            .trimIndent()

    val registrationForm =
        """
        {
            "type": "object",
            "title": "User Registration",
            "properties": {
                "username": {
                    "type": "string",
                    "title": "Username",
                    "minLength": 3,
                    "maxLength": 20,
                    "description": "Choose a username"
                },
                "email": {
                    "type": "string",
                    "title": "Email Address",
                    "pattern": "[A-Z0-9a-z._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,64}"
                },
                "age": {
                    "type": "integer",
                    "title": "Age",
                    "minimum": 13,
                    "maximum": 120
                },
                "role": {
                    "type": "string",
                    "title": "Role",
                    "enum": ["Resident", "Owner", "Manager", "Staff"]
                },
                "acceptTerms": {
                    "type": "boolean",
                    "title": "I accept the terms and conditions"
                }
            },
            "required": ["username", "email", "role", "acceptTerms"]
        }
    """
            .trimIndent()

    val settingsForm =
        """
        {
            "type": "object",
            "title": "App Settings",
            "properties": {
                "displayName": {
                    "type": "string",
                    "title": "Display Name",
                    "minLength": 1
                },
                "theme": {
                    "type": "string",
                    "title": "Theme",
                    "enum": ["Light", "Dark", "System"]
                },
                "fontSize": {
                    "type": "number",
                    "title": "Font Size",
                    "minimum": 10,
                    "maximum": 24
                },
                "notifications": {
                    "type": "boolean",
                    "title": "Enable Notifications"
                },
                "language": {
                    "type": "string",
                    "title": "Language",
                    "enum": ["English", "Spanish", "French", "German", "Arabic"]
                }
            },
            "required": ["displayName", "theme"]
        }
    """
            .trimIndent()
}
