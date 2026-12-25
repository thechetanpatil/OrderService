# ==========================================
# Stage 1: Build & Extract Layered JAR
# ==========================================
FROM eclipse-temurin:21-jdk-alpine AS builder
WORKDIR /build

# 1. Copy only Maven descriptor first to cache dependencies
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .
RUN chmod +x mvnw && ./mvnw dependency:go-offline -B

# 2. Copy source code and build the executable JAR
COPY src src
RUN ./mvnw clean package -DskipTests -B

# 3. Extract Spring Boot 4+ layers using jarmode=tools
WORKDIR /build
RUN java -Djarmode=tools -jar /build/target/*.jar extract --layers --launcher --destination extracted

# ==========================================
# Stage 2: Minimal Runtime Image (JRE 21)
# ==========================================
FROM eclipse-temurin:21-jre-alpine AS runtime
WORKDIR /app

# Security best practice: run as a non-root user
RUN addgroup -S spring && adduser -S spring -G spring

# Copy layers from least-frequently to most-frequently changing
COPY --from=builder --chown=spring:spring /build/extracted/dependencies/ ./
COPY --from=builder --chown=spring:spring /build/extracted/spring-boot-loader/ ./
COPY --from=builder --chown=spring:spring /build/extracted/snapshot-dependencies/ ./
COPY --from=builder --chown=spring:spring /build/extracted/application/ ./

USER spring:spring

# Expose default port (can be overridden by SERVER_PORT env var)
EXPOSE 8080

# JVM container-aware tuning for Java 21
ENV JAVA_OPTS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0"

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS org.springframework.boot.loader.launch.JarLauncher"]