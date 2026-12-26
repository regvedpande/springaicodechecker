# AI Code Checker

**Java · Spring Boot · WebFlux**

An experimental code-review interface with a Gemini one-shot integration and server-sent-event demonstration for line-by-line feedback.

## Explore the source

- [`codechecker/src/main/java/com/example/codechecker/controller/CodeCheckerController.java`](codechecker/src/main/java/com/example/codechecker/controller/CodeCheckerController.java)
- [`codechecker/src/main/java/com/example/codechecker/service/CodeCheckerService.java`](codechecker/src/main/java/com/example/codechecker/service/CodeCheckerService.java)
- [`codechecker/src/main/resources/templates/index.html`](codechecker/src/main/resources/templates/index.html)
- [`codechecker/pom.xml`](codechecker/pom.xml)

## Local development

```bash
cd codechecker
./mvnw spring-boot:run
```

The streaming path demonstrates heuristic feedback, not real AI streaming. Never send proprietary code, secrets or personal data to a model without permission. Configure any Gemini key locally; existing code requires configuration before live analysis.

[Back to engineering portfolio](https://github.com/regvedpande)
