# Playwright Java E-Commerce Automation Framework

A beginner-friendly, portfolio-ready UI automation framework using Java 17, Playwright, TestNG, Cucumber BDD, and Maven. Tests use the public SauceDemo practice site.


## Features
- Page Object Model (POM)
- Cucumber BDD feature scenarios
- TestNG runner
- Chromium / Firefox / WebKit selection
- Headless / headed mode via configuration
- Configurable base URL and timeout
- Failure screenshots attached to Cucumber and saved in `target/screenshots`
- Cucumber HTML and JSON reports

## Prerequisites
- JDK 17
- IntelliJ IDEA
- Maven (or IntelliJ's bundled Maven)

## Import into IntelliJ
1. Extract the project ZIP.
2. IntelliJ IDEA → Open → select the extracted project folder (the folder containing `pom.xml`).
3. Trust the project and allow Maven to import dependencies.
4. Open the Maven tool window and reload if needed.


## Install Playwright browsers
From the project root run:

```bash
mvn -q exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"
```
The project includes the Maven Exec plugin to run this command.

## Run tests
```bash
mvn clean test
```

Run headed mode:
```bash
mvn clean test -Dheadless=false
```

Run Firefox:
```bash
mvn clean test -Dbrowser=firefox
```

Run WebKit:
```bash
mvn clean test -Dbrowser=webkit
```

## Reports and evidence
- `target/cucumber-report.html`
- `target/cucumber.json`
- Failure screenshots: `target/screenshots/`

## Demo credentials
SauceDemo uses publicly documented demo credentials. This repository uses `standard_user / secret_sauce` for successful workflows and deliberately invalid credentials for a negative test. Verify the demo site's current behavior if it changes.


## GitHub
Create an empty GitHub repository, then from the project root:
```bash
git init
git add .
git commit -m "Initial Playwright Java framework"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/playwright-java-ecommerce-framework.git
git push -u origin main
```
