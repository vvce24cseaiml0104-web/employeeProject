FROM eclipse-temurin:21-jre

WORKDIR /app

COPY target/employeeProjects-1.0-SNAPSHOT.jar app.jar

CMD ["java", "-cp", "app.jar", "com.example.employeeProjects.App"]
