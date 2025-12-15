# API Automation Framework

Enterprise-standard API automation framework using Cucumber, Java, RestAssured, and Spark Reporter.

## Framework Features

- **Cucumber BDD**: Behavior-driven development with Gherkin syntax
- **RestAssured**: Powerful REST API testing library
- **TestNG**: Test execution and parallel testing support
- **Spark Reporter**: Beautiful HTML reports with ExtentReports
- **Configuration Management**: Environment-specific configurations
- **Modular Architecture**: Reusable components and utilities

## Project Structure

```
api-automation-framework/
├── src/
│   ├── main/java/com/automation/
│   │   ├── client/          # API client wrapper
│   │   ├── config/          # Configuration management
│   │   └── utils/           # Utility classes
│   ├── test/java/com/automation/
│   │   ├── runners/         # TestNG runners
│   │   └── stepdefinitions/ # Cucumber step definitions
│   └── test/resources/
│       └── features/        # Cucumber feature files
├── pom.xml                  # Maven dependencies
└── README.md
```

## Getting Started

### Prerequisites
- Java 11 or higher
- Maven 3.6+

### Installation
1. Clone the repository
2. Navigate to project directory
3. Run: `mvn clean install`

### Running Tests
```bash
# Run all tests
mvn test

# Run specific tags
mvn test -Dcucumber.filter.tags="@smoke"

# Run with TestNG XML
mvn test -DsuiteXmlFile=src/test/resources/testng.xml
```

### Configuration
Update `src/main/resources/config.properties` for different environments:
- base.url: API base URL
- Test credentials and data
- Report configurations

### Reports
- Spark Report: `test-output/SparkReport.html`
- Cucumber Reports: `target/cucumber-reports/`

## Test Endpoint
- **URL**: https://api.securelysync.com/api/users/clientSignIn
- **Method**: POST
- **Body**: 
  ```json
  {
    "organization_id": "tepv0725ndhl",
    "email": "pratik@yopmail.com", 
    "password": "Admin@1234"
  }
  ```