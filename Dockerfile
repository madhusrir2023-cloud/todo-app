FROM eclipse-temurin:17-jdk
COPY target/todo-app-1.0.jar app.jar
CMD ["java", "-cp", "app.jar", "com.todo.Main"]
