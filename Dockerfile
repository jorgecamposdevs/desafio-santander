# syntax=docker/dockerfile:experimental
FROM openjdk:17-jdk-slim as builder
WORKDIR /workspace/app
COPY . /workspace/app
RUN --mount=type=cache,target=/root/.gradle ./gradlew clean bootJar
RUN mkdir -p build/dependency && (cd build/dependency; jar -xf ../libs/*.jar)

FROM openjdk:17-jdk-slim
RUN addgroup --system spring && adduser --system --ingroup spring spring
USER spring:spring
COPY --from=builder /workspace/app/build/dependency/BOOT-INF/lib /app/lib
COPY --from=builder /workspace/app/build/dependency/META-INF /app/META-INF
COPY --from=builder /workspace/app/build/dependency/BOOT-INF/classes /app

