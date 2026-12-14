# Instructions for AI agents

- Run `mvn spotless:apply verify` before reporting a task as done.
- Do not change the quality gate configuration in `pom.xml` or
  `config/checkstyle/checkstyle.xml` without asking a human.
- Do not weaken or delete existing tests to make the build pass.
- Business rules and invariants are defined by humans. Ask if they are unclear.
