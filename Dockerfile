# Etapa 1: construir el JAR con Maven
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

# Copiar archivos del proyecto
COPY pom.xml .
COPY src ./src

# Construir el JAR
RUN mvn clean package -DskipTests

# Etapa 2: ejecutar el JAR
FROM eclipse-temurin:17
WORKDIR /app

# Copiar JAR generado
COPY --from=build /app/target/*.jar app.jar

# Puerto en el que corre Spring Boot
EXPOSE 8080

# Comando para iniciar la API
ENTRYPOINT ["java", "-jar", "app.jar"]
