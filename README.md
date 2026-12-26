![AI Code Checker — CODE REVIEW EXPERIMENT](docs/portfolio/cover.svg)

# AI Code Checker

[![Java tests](https://github.com/regvedpande/springaicodechecker/actions/workflows/ci.yml/badge.svg)](https://github.com/regvedpande/springaicodechecker/actions/workflows/ci.yml)

`Java` &nbsp; `Spring Boot` &nbsp; `WebFlux`

An experimental code-review interface with a Gemini one-shot integration and server-sent-event demonstration for line-by-line feedback.

[Explore the source](#explore-the-source) · [Local development](#local-development) · [Portfolio](https://github.com/regvedpande)

---

## At a glance

| AI experiment | What to explore |
| :--- | :--- |
| **Code-review endpoint** | Reactive service |
| **Simulated line analysis** | See the implementation and project-specific notes below. |

## Explore the source

- [`codechecker/src/main/java/com/example/codechecker/controller/CodeCheckerController.java`](codechecker/src/main/java/com/example/codechecker/controller/CodeCheckerController.java)
- [`codechecker/src/main/java/com/example/codechecker/service/CodeCheckerService.java`](codechecker/src/main/java/com/example/codechecker/service/CodeCheckerService.java)
- [`codechecker/src/main/resources/templates/index.html`](codechecker/src/main/resources/templates/index.html)
- [`codechecker/pom.xml`](codechecker/pom.xml)

## Security and quality

- Gemini credentials are read from `GEMINI_API_KEY` and transmitted through an API request header, never a query string.
- The model is configurable via `GEMINI_MODEL`; responses are parsed as structured JSON.
- Requests have input limits and a timeout. The heuristic stream uses POST and renders user-derived content as text.
- [Regression tests](codechecker/src/test/java/com/example/codechecker/service/CodeCheckerServiceTest.java) and [GitHub Actions](https://github.com/regvedpande/springaicodechecker/actions) verify the Java build.

## Local development

```bash
cd codechecker
# Set GEMINI_API_KEY in your shell for live AI review
./mvnw spring-boot:run
# Run tests: ./mvnw test
```

The streaming path demonstrates heuristic feedback, not real AI streaming. Never send proprietary code, secrets or personal data to a model without permission. Configure any Gemini key locally; the live analysis uses environment-based configuration.

---

<sub>Regved Pande · [Engineering portfolio](https://github.com/regvedpande)</sub>
