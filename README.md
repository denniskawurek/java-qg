# guardrails-demo

Minimal Java 25 / Maven project which shows quality gates for AI-generated code.

The gates are deterministic. They give the same result no matter if a human or an AI agent wrote the code, so they can be a required step before a change is handed over for review.

## Gates

| Goal | Tool | Runs at |
| :--- | :--- | :--- |
| Bug patterns | [Error Prone](https://errorprone.info/) | `mvn compile` |
| Null safety | [NullAway](https://github.com/uber/nullaway) + [JSpecify](https://jspecify.dev/) | `mvn compile` |
| Example tests | [JUnit 5](https://junit.org/) | `mvn test` |
| Property-based tests | [jqwik](https://jqwik.net/) | `mvn test` |
| Architecture rules | [ArchUnit](https://www.archunit.org/) | `mvn test` |
| Formatting | [Spotless](https://github.com/diffplug/spotless) (google-java-format) | `mvn validate` |
| Conventions | [Checkstyle](https://checkstyle.org/) | `mvn verify` |
| Mutation testing | [Pitest](https://pitest.org/) | on demand |

## Requirements

- JDK 25
- Maven 3.9+

## Quick start

```sh
# format the code, compile, test and run Checkstyle
mvn spotless:apply verify

# mutation testing
mvn org.pitest:pitest-maven:mutationCoverage
```

The Pitest report is written to `target/pit-reports/index.html`.

Run the example app:

```sh
mvn compile exec:java -Dexec.mainClass=de.dkwr.infra.ConsoleApp -Dexec.args="100 10 VIP"
```

Spotless checks the formatting in the `validate` phase, so a build fails on any formatting difference. Run `mvn spotless:apply` first to fix it.

## Project structure

```text
.
├── AGENTS.md                       # rules for AI agents
├── config/checkstyle/checkstyle.xml
├── pom.xml
└── src
    ├── main/java/de/dkwr
    │   ├── domain/DiscountCalculator.java
    │   └── infra/ConsoleApp.java
    └── test/java/de/dkwr
        ├── architecture/ArchitectureTest.java
        └── domain
            ├── DiscountCalculatorTest.java         # @Test: exact business rules
            └── DiscountCalculatorProperties.java   # @Property: invariants
```

## Try to break it

The gates are only useful if they fail. Some experiments:

| Change | Gate which fails |
| :--- | :--- |
| In `DiscountCalculator`, use `promoCode.equals("VIP")` | NullAway |
| Compare strings with `promoCode == "VIP"` | Error Prone |
| Change `percent > 100` to `percent > 101` | Example test |
| Change `Math.min(100, ...)` to `Math.max(100, ...)` | Property test and example test |
| Remove all assertions from a test | Pitest (survived mutants) |
| Import `de.dkwr.infra` from `domain` | ArchUnit |
| Rename a method to `Apply_Discount` | Checkstyle |
| Use a wrong indentation | Spotless |

## Notes

- **Error Prone severity:** Only NullAway is set to `ERROR`. Most Error Prone checks are warnings by default. Use `-Werror` or `-Xep:<CheckName>:ERROR` to fail the build on them.
- **jqwik:** Version 1.9.3 is pinned, as later versions contain an [anti-AI usage clause](https://jqwik.net/docs/current/user-guide.html#anti-ai-usage-clause). Read it before you use jqwik in a project with AI agents.
- **Versions:** All versions are defined in the `<properties>` of the `pom.xml`. Error Prone, Pitest and google-java-format need to support the JDK in use.
- **AGENTS.md:** Tells agents to run the gates before reporting a task as done, and to not change the gate configuration or weaken tests.

