**Author:** Jaqueline Ristow

# BTA Fresh Market – UI Test Automation with Selenium & Java

This project focuses on UI test automation for the BTA Fresh Market application using Java, Selenium WebDriver, and TestNG. It includes eight automated test cases, follows the Page Object Model (POM) design pattern, and uses GitHub Actions for continuous test execution.

## Prerequisites
- Java 17
- Apache Maven
- Google Chrome

## Running the Tests
Run the automated test suite in headless mode (without opening the browser window):

```bash
mvn test -Dheadless=true
```

## Automated Test Cases

| Test Case | Test Method | Acceptance Criteria |
|---|---|---|
| TC1 | noUsername | AC-01.3 |
| TC2 | noPassword | AC-01.3 |
| TC3 | wrongPassword | AC-01.5 |
| TC4 | lockedOutUser | AC-01.6 |
| TC5 | successfulLogin | AC-01.1 |
| TC6 | slow_Login | — |
| TC7 | addAndRemoveFromCart | AC-05.1, AC-06.3, AC-06.5 |
| TC8 | checkoutShowsOrderConfirmation | AC-07.4, AC-07.5 |

## Project Structure

| Directory / File | Description |
|---|---|
| `pom.xml` | Maven configuration file, including Selenium WebDriver and TestNG dependencies. |
| `src/test/java/bta/pages/` | Page Object classes: `LoginPage`, `CatalogPage`, `CartPage`, `CheckoutPage`, and `OrderConfirmationPage`. |
| `src/test/java/bta/tests/` | Automated test classes covering TC1 to TC8. |
| `src/test/java/bta/BaseTest.java` | Base test class responsible for WebDriver setup and teardown. |
| `.github/` | GitHub Actions workflow for automated test execution. |
| `.gitignore` | Excludes generated files, including the `target` folder and screenshots. |

## Tools & Technologies

- Java 17
- Selenium WebDriver
- TestNG
- Apache Maven
- GitHub Actions
- Page Object Model (POM)
- UI Test Automation

## Continuous Integration (CI)

The GitHub Actions workflow automatically executes the test suite whenever changes are pushed to the repository.

The workflow runs the Maven command in headless mode and uses the `SHOP_URL` repository variable to access the BTA Fresh Market application.

A successful run indicates that all automated tests passed. If a test fails, the GitHub Actions logs provide details to help identify the issue.

The workflow also generates a TestNG report, which can be downloaded from the GitHub Actions run artifacts.

When running the tests locally, Maven generates the test reports in the `test-output` folder.
