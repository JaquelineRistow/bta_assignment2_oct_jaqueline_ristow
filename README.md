Student name: Jaqueline Ristow
Assignment: Assignment 2 Selenium

# Assignment 2

Eight automated tests of BTA Fresh Market, written in Java with Selenium and TestNG, built with page objects and a `BaseTest`, and run by GitHub Actions on every push.

## Set up
Java 17, Maven, Chrome

## How to run
mvn test -Dheadless=true

## Tests
TC1  noUsername            AC-01.3
TC2  noPassword            AC-01.3
TC3  wrongPassword         AC-01.5
TC4  lockedOutUser         AC-01.6
TC5  successfulLogin       AC-01.1
TC6  slow_Login
TC7  addAndRemoveFromCart  AC-05.1, AC-06.3, AC-06.5
TC8  checkout              AC-07.4, AC-07.5

## What is in this repository

| File | What it is |
|---|---|
| `README.md` | Project documentation. |
| `pom.xml` | The Maven project: Selenium and TestNG. Keep it as it is. |
| `src/test/java/bta/pages/` | Your page objects: `LoginPage`, `CatalogPage`, `CartPage`, `CheckoutPage` and `OrderConfirmationPage`. |
| `src/test/java/bta/tests/` | Your tests, TC1 to TC8. `BaseTest` goes in `src/test/java/bta/`. |
| `.github/` | Runs your tests on GitHub each time you push. Do not edit it. |
| `.gitignore` | Leaves out the `target` folder and your screenshots. |

## How the check works

Every push starts a run in the **Actions** tab. It runs `mvn test -Dheadless=true -DbaseUrl=<SHOP_URL>` and keeps the test reports.
**Green** means every test passed. **Red**: open the run and read which test failed.
The run also keeps the **TestNG report**: open the run, download the **test-reports** file at the bottom of its page, unzip it and open `test-output/index.html`.
On your own computer, `mvn test` writes the same report to the `test-output` folder.

Before the first run, set the repository variable: Settings → Secrets and variables → Actions → **Variables** → New repository variable.
Name it **`SHOP_URL`** and give it the address of the online student site, with no slash at the end.

Name this repository `bta_assignment2_oct_` followed by your name in lower case with underscores, and add `AndreAcademy` as a collaborator.
