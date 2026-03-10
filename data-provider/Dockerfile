FROM eclipse-temurin:17-jdk AS build
WORKDIR /app
COPY target/data-provider-1.0.0.jar app.jar
EXPOSE 8080
CMD ["java", "-jar", "app.jar"]