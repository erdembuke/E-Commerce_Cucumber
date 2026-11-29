# E-Commerce Cucumber

UI test automation framework for e-commerce login flows, built with Cucumber, Selenium and JUnit 5.

[![UI Tests](https://github.com/erdembuke/E-Commerce_Cucumber/actions/workflows/tests.yml/badge.svg?branch=master)](https://github.com/erdembuke/E-Commerce_Cucumber/actions/workflows/tests.yml)
![Java](https://img.shields.io/badge/Java-17-orange)
![Cucumber](https://img.shields.io/badge/Cucumber-7-brightgreen)
![Selenium](https://img.shields.io/badge/Selenium-4-blue)

## Tech Stack

| Area | Tool |
|---|---|
| Language | Java 17 |
| BDD | Cucumber 7 on JUnit 5 Platform |
| Browser automation | Selenium 4 (drivers resolved by Selenium Manager) |
| Dependency injection | PicoContainer |
| Reporting | Allure |
| Logging | SLF4J + Log4j2 |
| Build / CI | Maven Wrapper, GitHub Actions |

## Key Features

- **Parallel execution** with a `ThreadLocal` WebDriver per scenario
- **Scenario-scoped dependency injection** (PicoContainer), no static state shared between steps
- **Page Object Model** with private elements, business methods and a wait-safe `BasePage` (explicit waits only)
- **Declarative Gherkin** with parameterized steps and a tag strategy (`@smoke`, `@regression`, `@manual`, `@local-only`)
- **Layered config**: `-D` system property > environment variable > properties file, with fail-fast errors
- **Secrets kept out of git**, provided locally by a git-ignored file and on CI by GitHub Secrets
- **Allure report** with a screenshot attached to every failed scenario
- **CI on every pull request**, required to pass before merging

## Project Structure

```
src/test/java
├── core/driver          # DriverFactory (creates browsers), DriverManager (ThreadLocal storage)
├── pages                # BasePage + page objects per site (amazon, n11)
├── stepdefinitions      # Step definitions per feature, Hooks (screenshot, teardown, logging)
├── runners              # JUnit 5 suite entry point
└── utilities            # ConfigReader, AssertionUtils
src/test/resources
├── features             # Gherkin feature files per site
├── config               # config.properties, secrets.properties.example
├── junit-platform.properties   # Cucumber options: glue, plugins, tags, parallelism
├── allure.properties
└── log4j2.xml
```

## Getting Started

### Prerequisites

- **JDK 17**
- **Google Chrome** (or Firefox / Edge / Safari, see [Running Tests](#running-tests))
- Maven is **not** required: the Maven Wrapper (`./mvnw`) downloads the right version
- Optional: [Allure CLI](https://allurereport.org/docs/install/) to view reports (`brew install allure`)

### Setup

```bash
git clone https://github.com/erdembuke/E-Commerce_Cucumber.git
cd E-Commerce_Cucumber
cp src/test/resources/config/secrets.properties.example src/test/resources/config/secrets.properties
```

Fill in `secrets.properties` with your own test accounts. The file is git-ignored.

> Most scenarios need real accounts (a registered Amazon email, an n11 account).
> Without them, those scenarios fail fast with a message naming the missing key.

### Run

```bash
./mvnw clean test
```

## Running Tests

| Command | Runs |
|---|---|
| `./mvnw test` | All automated scenarios (`not @manual`) |
| `./mvnw test -Dcucumber.filter.tags=@smoke` | Smoke tests only |
| `./mvnw test -Dcucumber.filter.tags="@amazon and not @manual"` | One site |
| `./mvnw test -Dbrowser=firefox` | Another browser (`chrome`, `firefox`, `edge`, `safari`) |
| `./mvnw test -Dheadless=true` | Without opening a browser window |
| `./mvnw test -Dcucumber.execution.parallel.enabled=false` | Serially (easier debugging) |

### Tags

| Tag | Meaning |
|---|---|
| `@amazon`, `@n11` | Site |
| `@login` | Module |
| `@regression` | Full regression set |
| `@smoke` | Critical, fast checks |
| `@manual` | Cannot be automated (e.g. email OTP), always skipped |
| `@local-only` | Blocked on CI runners, run locally |

## Configuration

Each value is resolved in this order, first match wins:

1. System property: `-Dbrowser=firefox`
2. Environment variable: `AMAZON_VALID_EMAIL` (key uppercased, dots become underscores)
3. `config/config.properties` and `config/secrets.properties`

| Key | Default | Description |
|---|---|---|
| `browser` | `chrome` | `chrome`, `firefox`, `edge`, `safari` |
| `headless` | `false` | Run without a visible window |
| `amazon.url`, `n11.url` | site URLs | Base URLs |
| `amazon.valid.email`, `amazon.valid.password` | – | Secret, in `secrets.properties` |
| `n11.valid.email`, `n11.valid.password` | – | Secret, in `secrets.properties` |

Cucumber options (tags, plugins, parallelism) live in `junit-platform.properties` and can be overridden with `-D` in the same way.

## Reports

```bash
allure serve target/allure-results
```

- Failed scenarios include a screenshot named after the scenario
- Logs are written to the console and to `target/logs/test.log`, with thread names for parallel runs
 
## Design Decisions

```
Feature files  →  Step definitions  →  Page objects  →  BasePage  →  DriverManager  →  DriverFactory
(what)            (assertions)         (business         (waits,      (ThreadLocal)     (browser
                                        methods)          clicks)                         options)
```

- **Assertions live in steps, not pages.** Pages return state, tests decide what is correct.
- **Navigation is a visible step, not a hook.** Hooks only do technical work (screenshots, teardown, logging).
- **Page objects are injected, not created with `new`.** All steps in a scenario share the same instances.
- **Explicit waits only.** Implicit waits are disabled to avoid unpredictable timeouts.
- **Options in properties, not in the runner.** Values in `junit-platform.properties` can be overridden per run; runner annotations cannot.

## CI

GitHub Actions runs the suite headless on every pull request to `master` and on every push to `master`.
Allure results and logs are uploaded as build artifacts. The `master` branch requires this check to pass before merging.

## Notes

- **Amazon** occasionally shows a "continue shopping" bot check page to CI runners, which makes CI runs flaky. Re-run the job if it fails on the home page step.
- **Amazon valid login** requires an email OTP and is tagged `@manual`.
- **n11** is protected by Cloudflare, which blocks CI runners (datacenter IPs). It is tagged `@local-only` and runs locally.
- Tests run against live production sites, so page changes or bot protection can cause failures unrelated to the framework.
