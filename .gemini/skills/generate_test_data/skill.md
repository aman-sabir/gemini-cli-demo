---
name: generate_test_data
description: Generates a realistic set of static Java objects (Orders, Customers, Addresses) for testing purposes.
---
# Skill: Generate Test Data

When instructed to run this skill, formulate a Java code block containing a method that returns a `List<LegacyOrderProcessor.Order>`.

The returned list should contain at least 5 carefully crafted orders that exercise various combinations of our business logic:
- Some orders with status "COMPLETED", others "PENDING" or "CANCELLED".
- Some orders belonging to active customers (`isActive = true`), others inactive.
- Mix of target countries, specifically ensuring there are customers from "US", "UK", and some with a `null` country.
- Include a realistic spread of numerical `amount` values.
- Crucially, include at least one edge case (e.g., null customer, null address, or null status).

Do not modify existing files. Provide the code block directly in the terminal output so it can be easily copied by the user. Do not explain the code unless asked.
