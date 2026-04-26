# Selenium Automation Framework (BlazeDemo)

## Overview

This project is a Selenium-based test automation framework built using Java, TestNG, and Maven.
It automates the flight booking flow on the BlazeDemo website.

---

## Tech Stack

* Java
* Selenium WebDriver
* TestNG
* Maven
* Apache POI (for Excel handling)

---

## Framework Design

* **Page Object Model (POM)** design pattern
* **Data-driven testing** using Excel
* **Reusable utilities** for common functions

---

## Project Structure

```
src/main/java
  ├── base        → WebDriver setup
  ├── pages       → Page classes (HomePage, FlightsPage, PurchasePage)
  ├── utils       → Utilities (ExcelUtil)

src/test/java
  ├── tests       → Test classes (PurchaseTest)
  ├── utils       → DataProvider

testng.xml        → Test execution configuration
pom.xml           → Maven dependencies
```

---

## Features

* Flight search and booking automation
* Data-driven testing using Excel
* Clean separation of test logic and page objects
* Explicit waits implementation

---

## Test Flow

1. Select departure and destination cities
2. Search flights
3. Choose a flight
4. Enter passenger details from Excel
5. Complete booking

---

## How to Run Tests

### Using Maven

```
mvn clean test
```

### Using TestNG XML

Right click on `testng.xml` → Run

---

## Data Handling

Test data is stored in:

```
src/test/resources/testdata.xlsx
```

---

## Author
Manorama Sahoo
