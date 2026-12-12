FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY 01_Proyecto/pom.xml ./pom.xml
COPY 01_Proyecto/src ./src
RUN mvn -q package
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/gestion-solicitudes-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
