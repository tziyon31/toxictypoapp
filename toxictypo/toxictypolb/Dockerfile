FROM maven:3.6.3-jdk-8 AS build
WORKDIR /app
ARG ARTIFACTORY_HOST
ARG ARTIFACTORY_USERNAME
ARG ARTIFACTORY_PASSWORD
COPY settings.xml /root/.m2/settings.xml
RUN sed -i "s#http://artifactory:8081#http://${ARTIFACTORY_HOST}#g" /root/.m2/settings.xml
COPY pom.xml .
RUN mvn -B -q -DskipTests dependency:go-offline
COPY src ./src
RUN ARTIFACTORY_USERNAME="${ARTIFACTORY_USERNAME}" \
    ARTIFACTORY_PASSWORD="${ARTIFACTORY_PASSWORD}" \
    mvn -B clean verify
FROM eclipse-temurin:8-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
