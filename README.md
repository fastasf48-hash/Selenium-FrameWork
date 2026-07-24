# Selenium Java Framework

Reusable Selenium WebDriver + TestNG automation framework template. This repo contains
structure and utilities only — no product-specific tests. Fork or copy it as the starting
point for a new project.

## Stack

- Java 17
- Selenium 4
- TestNG (parallel execution, listeners, retry)
- WebDriverManager (automatic driver binaries)
- Log4j2 (logging)
- ExtentReports (HTML test reports)
- Jackson (JSON test data)
- Apache POI (Excel test data)

## Structure

```
src/main/java/com/framework/
  base/         BasePage, BaseTest - parent classes for page objects and tests
  config/       ConfigReader - reads config.properties, overridable via -D system props
  driver/       DriverManager - thread-safe WebDriver factory (chrome/firefox/edge)
  listeners/    TestListener (reporting + screenshot-on-failure), RetryAnalyzer
  reports/      ExtentManager - ExtentReports setup
  utils/        WaitUtils, ElementUtils, ScreenshotUtils, JsonUtils, ExcelUtils

src/main/resources/
  config.properties   browser, base URL, timeouts, output dirs
  log4j2.xml          logging config

src/test/java/com/framework/
  pages/        Example page object (SamplePage)
  tests/        Example test (SampleTest)

testng.xml      suite definition, parallel execution, listener registration
```

## Usage

1. Update `src/main/resources/config.properties` with your app's `base.url` and desired
   `browser`.
2. Add page objects under `src/test/java/.../pages`, extending `BasePage`.
3. Add tests under `src/test/java/.../tests`, extending `BaseTest`.
4. Run:

   ```
   mvn test
   ```

   Override config at the command line, e.g.:

   ```
   mvn test -Dbrowser=firefox -Dheadless=true
   ```

5. HTML report is written to `reports/`, screenshots of failures to `screenshots/`,
   logs to `logs/`.

## Notes

- `DriverManager` uses a `ThreadLocal<WebDriver>` so `testng.xml`'s `parallel="methods"`
  works safely out of the box.
- `WaitUtils` / `ElementUtils` wrap explicit waits so page objects shouldn't need raw
  `WebDriverWait` calls.
- `ExcelUtils.toDataProvider(...)` converts a spreadsheet into a TestNG `@DataProvider`
  source for data-driven tests.
