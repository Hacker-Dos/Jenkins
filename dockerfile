FROM eclipse-temurin:21-jdk


# Copy your JAR into the container
COPY target/app.jar app.jar



# Run the JAR
ENTRYPOINT ["java","-jar","/app.jar"]