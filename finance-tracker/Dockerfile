# Build stage
FROM maven:3.9.8-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:17-jre-alpine
# Создаем непривилегированного пользователя
RUN addgroup -S spring && adduser -S spring -G spring

WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

# Устанавливаем владельца файла
RUN chown spring:spring app.jar
# Переключаемся на непривилегированного пользователя
USER spring

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]