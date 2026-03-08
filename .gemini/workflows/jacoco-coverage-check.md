---
description: Run Jacoco test coverage and analyze the report to ensure code quality meets defined thresholds.
---
# Jacoco Coverage Check

This workflow ensures that test coverage remains acceptable and helps identify areas lacking tests.

1.  **Run Tests:** Execute `./gradle/bin/gradle test jacocoTestReport`.
// turbo-all
2.  **Read Report:** Read the generated HTML or XML report index. This is likely located at `build/reports/jacoco/test/html/index.html`. You only need to extract the overall coverage percentage for the `LegacyOrderProcessor` class.
3.  **Analyze & Action:** If the overall code coverage for instructions or branches is below 80%, identify one untested code path (based on the report or a quick static analysis of the source vs test assertions) and suggest a new test method to add to `LegacyOrderProcessorTest.java` to improve coverage. If coverage is 80% or above, output "Coverage looks good! Great job."
