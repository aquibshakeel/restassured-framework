# Base image with JDK 21
FROM gradle:8.6-jdk21 AS build

WORKDIR /app

# Copy project files
COPY . .

# Run Gradle build (skip tests initially)
RUN gradle clean assemble -x test

# Run tests and generate Allure results
ENTRYPOINT ["gradle", "clean", "test", "allureReport"]
