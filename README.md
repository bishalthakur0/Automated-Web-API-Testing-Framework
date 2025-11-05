# Automated Web & API Testing Framework

## 1. Project Overview
This project aims to build a unified, scalable UI + API automation testing framework capable of validating end-to-end functionalities of a modern e-commerce platform (or any enterprise application). The goal is to provide high maintainability, reusability, faster regression cycles, support for CI/CD, and combined UI and API workflows.

## 2. Objectives
- Automate web UI workflows using Selenium + TestNG
- Automate critical API services using Rest Assured
- Provide hybrid framework architecture (POM + Data-driven + Utility-layer)
- Enable parallel test execution
- Integrate with Jenkins CI/CD pipeline
- Provide Allure/Extent reporting
- Add configuration-driven execution
- Create industry-standard folder structure

## 3. Scope
### 3.1 In-Scope
**UI Automation**
- Login
- User registration
- Product search
- Filter & sort
- Add to cart
- Checkout flow
- Payment simulation
- Order history validation

**API Automation**
- Auth API
- Product API
- Cart API
- Order API
- Payment API
- Schema validation
- Status code & response validation
- Negative test scenarios

**Framework Capabilities**
- Page Object Model
- API request/response wrapper
- Test data from JSON/Excel (Data-driven testing examples included)
- Custom logger (Log4j2)
- Base test class
- Retry mechanism
- Assertions helper
- Parallel execution (via TestNG XML)
- Environment switching (dev/stage/prod)

### 3.2 Out of Scope
- Mobile automation
- Performance testing
- Security testing
- Database automation (optional to add later)

## 4. Tech Stack
- Java 8+
- Selenium WebDriver
- TestNG
- Rest Assured
- Maven
- Jenkins
- Allure Reports / Extent Report
- Log4j2
- JSON / Excel
- GitHub

## 5. Folder Structure
```
/src
  /main
    /java
      /base
      /pages
      /api
      /utils
      /config
  /test
    /java
      /uiTests
      /apiTests
/resources
  config.properties
  testdata.json
  log4j2.xml
testng.xml
pom.xml
README.md
Jenkinsfile
```