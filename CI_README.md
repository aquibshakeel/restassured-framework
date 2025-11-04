
CI Notes:
- The pipeline uses the official gradle:jdk21 image. This includes Gradle & JDK 21.
- Allure CLI is downloaded in the report job to generate HTML from results.
- Ensure your runner has network access to download the Allure zip and Gradle distribution.
