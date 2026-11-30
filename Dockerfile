# Stage 1: Compilacion con Gradle y JDK 25
FROM gradle:9-jdk25 AS build
WORKDIR /app

COPY build.gradle settings.gradle ./
COPY gradle ./gradle
RUN gradle dependencies --no-daemon || true

COPY src ./src
RUN gradle bootJar --no-daemon

# Stage 2: Ejecucion con OpenJDK 25
FROM eclipse-temurin:25-jdk AS runtime
WORKDIR /app

COPY --from=build /app/build/libs/discografica-1.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]