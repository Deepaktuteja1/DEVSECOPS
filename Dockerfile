FROM eclipse-temurin:21-jre
WORKDIR /app
COPY target/employee-api.jar app.jar
EXPOSE 8087
USER 10001
ENTRYPOINT ["java", "-jar", "app.jar"]
