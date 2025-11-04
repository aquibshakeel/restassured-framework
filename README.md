
# ReqRes Demo Framework v4 (Java 21, Gradle, TestNG, RestAssured)

This framework mirrors the original wealth automation project structure and is enhanced for:
- Java 21 (Gradle toolchain)
- RestAssured 5.5.0
- Jackson Databind 2.17.2
- Log4j 2.23.1
- PostgreSQL placeholder driver
- TestNG 7.10.2
- Allure 2.25.0 + ExtentReports
- JSON Schema validation utilities
- Gradle wrapper included (placeholder jar) for CI

Run locally:
1. Ensure Java 21 is installed or available in CI.
2. Run tests:
   ./gradlew clean test
3. Serve Allure (requires Allure CLI installed):
   allure serve allure-results

CI (GitLab):
- .gitlab-ci.yml is configured to use gradle:jdk21 and will generate Allure HTML in pipeline.
