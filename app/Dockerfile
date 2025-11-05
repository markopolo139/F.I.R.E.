FROM gradle:8.5.0-jdk21 AS build
WORKDIR /home/gradle/src
COPY build.gradle.kts settings.gradle.kts gradlew gradlew.bat ./ 
COPY gradle ./gradle
COPY src ./src
RUN ./gradlew build -x test

FROM eclipse-temurin:21-jdk-jammy
WORKDIR /app
COPY --from=build /home/gradle/src/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]