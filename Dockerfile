# Dockerfile
FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app

# Copy the built jar from target folder
COPY target/TestingProject-0.0.1-SNAPSHOT.jar app.jar

# Copy wait-for-it script
COPY wait-for-it.sh /wait-for-it.sh
RUN ["chmod", "+x", "/wait-for-it.sh"]

# Wait for MySQL and Kafka before starting backend
ENTRYPOINT ["/wait-for-it.sh", "mysql:3306", "--timeout=60", "--", "/wait-for-it.sh", "kafka:9092", "--timeout=60", "--", "java", "-jar", "app.jar"]