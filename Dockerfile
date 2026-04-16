FROM eclipse-temurin:17-jdk as builder
WORKDIR /workspace/app
COPY . .
RUN ./gradlew clean bootJar

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /workspace/app/build/libs/*.jar app.jar

ENTRYPOINT ["java","-jar","app.jar"]

