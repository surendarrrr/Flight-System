FROM eclipse-temurin:17-jre-alpine

#ADD the pre-built JAR file
ADD target/flightSystem-0.0.1-SNAPSHOT.jar flightSystem-0.0.1-SNAPSHOT.jar

# Expose the application port
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "/flightSystem-0.0.1-SNAPSHOT.jar"]