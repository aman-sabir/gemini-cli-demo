# Project Rules

These rules apply across the entire `gemini-cli-demo` project. Please follow them whenever you generate or refactor code.

1.  **Immutability First:** Prefer `final` for variables unless mutation is explicitly required.
2.  **Modern Variable Declaration:** Use `var` for local variables with initializers (requires Java 10+).
3.  **Logging:** Do not use `System.out.println`. If logging or tracing is requested or seems appropriate for complex logic, use standard Java `java.util.logging.Logger` or a simple comment placeholder indicating where a proper logger (like SLF4J) would go.
4.  **Null Safety:** Ensure code is robust against `null` values, preferably using `java.util.Optional` where appropriate, rather than multiple nested `if (obj != null)` checks.
