# Periplus Shopping Cart Automation Test

Automated testing for Periplus online store shopping cart functionality using Selenium WebDriver and TestNG.

## Technologies Used

- **Java 21**: Programming language
- **Selenium 4.41.0**: Web browser automation
- **TestNG 7.12.0**: Test framework and organization
- **Gradle**: Build tool and dependency management
- **Selenium Manager**: Automatic ChromeDriver management (built-in)

## Prerequisites

- Java 21
- Gradle
- Google Chrome browser
- Periplus account (register at https://www.periplus.com/)

## How to Run

1. **Configure credentials** in `src/test/java/com/ihsaan/periplusautomationtest/ShoppingCartTest.java`:

```java
private static final String EMAIL = "your-email@example.com";
private static final String PASSWORD = "your-password";
```

2. **Run the test**:

```bash
.\gradlew test
```

## Test Results

Test results will be generated in:

```
build/reports/tests/test/index.html
```
