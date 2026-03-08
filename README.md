# Gemini CLI Demo: Java Edition

This project is designed to demonstrate the power of the Gemini CLI in a realistic Java environment. It highlights code comprehension, idiomatic refactoring, and AI-assisted Root Cause Analysis (RCA) for failing tests.

## Prerequisites
- Java 17+
- Gemini CLI installed and authenticated
- Run `gemini` to enter the interactive CLI session.

## Demo Script (Execute inside the Gemini shell)

### 1. Code Comprehension
Show how Gemini can instantly summarize dense, legacy Java code.

**Prompt:**
```text
explain src/main/java/com/demo/orders/LegacyOrderProcessor.java --focus="explain the business logic and identify potential null pointer risks"
```

### 2. Idiomatic Refactoring
Show how Gemini can take nested, imperative loops and rewrite them into modern, functional Java Streams.

**Prompt:**
```text
refactor src/main/java/com/demo/orders/LegacyOrderProcessor.java "Refactor this calculateTotalCompletedOrders method to use modern Java Streams and Optionals. Make it robust against nulls."
```

### 3. Root Cause Analysis (RCA)
Show how Gemini can parse a massive Gradle build failure and immediately point to the logical error in the test assertion.

**Command:**
```bash
./gradle/bin/gradle test | gemini analyze "Why did this Gradle build fail? Tell me exactly which file and line to fix, and what the correct assertion value should be."
```

### 4. Context-Driven Rules
Demonstrate that Gemini automatically respects `.gemini/rules.md`. We instruct it to add a method, and it will use `var` and `java.util.logging`.

**Prompt:**
```text
add a method to LegacyOrderProcessor to count all active customers in the provided list.
```

### 5. Automated Skills
Demonstrate reusable skills defined in `.gemini/skills/generate_test_data/skill.md`.

**Prompt:**
```text
run skill generate_test_data
```

### 6. Conductor Workflows
Demonstrate multi-step orchestration using `.gemini/workflows/jacoco-coverage-check.md`.

**Command:**
```bash
gemini run workflow jacoco-coverage-check
```

## Setup Instructions (for the presenter)
If you want to reset the demo, simply `git checkout -- .` to discard the refactored changes before the next presentation.
