FROM maven:3.9.6-eclipse-temurin-21-jammy as builder
WORKDIR /app
COPY pom.xml ./
COPY src/ ./src/
RUN mvn package

FROM eclipse-temurin:21-jre-jammy
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar

CMD ["java", "-jar", "app.jar"]
