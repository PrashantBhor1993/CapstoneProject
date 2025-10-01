# NSE Stock Test Automation

This project is a Selenium + TestNG automation framework to validate NSE stock data, including **52-week high and low** values, by comparing actual UI data with expected values stored in JSON files.

---

## Table of Contents

- [Project Overview](#project-overview)
- [Technologies Used](#technologies-used)
- [Setup Instructions](#setup-instructions)
- [How to Run Tests](#how-to-run-tests)
- [Reporting](#reporting)

---

## Project Overview

The framework fetches stock data from NSE website, validates it against predefined JSON test data, and reports mismatches.

**Features:**
- JSON-based test data management
- Selenium WebDriver support for Chrome and Edge
- TestNG for test management
- Parallel test execution support
- Console logging of expected vs actual data

---

## Technologies Used

- **Java 17**
- **Selenium 4.23.0**
- **TestNG 7.10.2**
- **WebDriverManager 5.9.2**
- **Jackson Databind** (for JSON parsing)
- **Maven** (for dependency management)
- **IntelliJ IDEA 2025**

---

---

## Setup Instructions

1. **Clone the repository**
   ```bash
   git clone <repository-url>
Reporting

Console prints expected vs actual values

TestNG HTML report available at target/surefire-reports

Optional: ExtentReports integration for detailed HTML reporting


