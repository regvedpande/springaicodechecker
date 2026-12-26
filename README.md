![AI Code Checker — CODE REVIEW EXPERIMENT](docs/portfolio/cover.svg)

# AI Code Checker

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

## Local development

```bash
cd codechecker
./mvnw spring-boot:run
```

The streaming path demonstrates heuristic feedback, not real AI streaming. Never send proprietary code, secrets or personal data to a model without permission. Configure any Gemini key locally; existing code requires configuration before live analysis.

---

<sub>Regved Pande · [Engineering portfolio](https://github.com/regvedpande)</sub>
