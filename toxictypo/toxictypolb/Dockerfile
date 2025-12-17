FROM maven:3.6.3-jdk-8 AS build
WORKDIR /app

ARG ARTIFACTORY_USERNAME
ARG ARTIFACTORY_PASSWORD
ARG ARTIFACTORY_HOST

COPY settings.xml .
RUN mkdir -p /root/.m2 && \
    sed -i "s/artifactory:8081/${ARTIFACTORY_HOST}/g" settings.xml && \
    sed -i "s/\${env.ARTIFACTORY_USERNAME}/$ARTIFACTORY_USERNAME/g" settings.xml && \
    sed -i "s/\${env.ARTIFACTORY_PASSWORD}/$ARTIFACTORY_PASSWORD/g" settings.xml && \
    mv settings.xml /root/.m2/settings.xml

COPY pom.xml .
COPY src ./src

RUN mvn -U clean verify
FROM eclipse-temurin:8-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
