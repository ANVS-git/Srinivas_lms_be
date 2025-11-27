# # Use the Eclipse Temurin JDK 17 base image
# FROM eclipse-temurin:17-jdk-jammy
#
# # Setting working directory inside the container
# WORKDIR /app
#
# # Copying the jar file from target folder to the container
# COPY target/*.jar app.jar
#
# # Exposing the port our Spring Boot app runs on
# EXPOSE 8192
#
# # Command to run the application
# ENTRYPOINT ["java", "-jar", "app.jar"]



# To build the jar inside the container itself and run using that jar file

# Step 1: Build using Maven inside container
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src

RUN mvn -q -e -DskipTests package

# Step 2: Run final JAR
FROM eclipse-temurin:17-jdk-jammy
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8192
ENTRYPOINT ["java", "-jar", "app.jar"]



# TO run using only src without jar file

# # Use Maven with Java 17
# FROM maven:3.9.6-eclipse-temurin-17
#
# WORKDIR /app
#
# # Copy only pom.xml first (to cache dependencies)
# COPY pom.xml .
#
# RUN mvn dependency:go-offline -B
#
# # Copy entire project
# COPY . .
#
# # Run spring boot directly (NO jar)
# CMD ["mvn", "spring-boot:run"]
