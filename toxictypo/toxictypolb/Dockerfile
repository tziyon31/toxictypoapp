FROM maven:3.9.6-eclipse-temurin-8 AS build
WORKDIR /app
ARG ARTIFACTORY_HOST
ARG ARTIFACTORY_USERNAME
ARG ARTIFACTORY_PASSWORD
ENV ARTIFACTORY_HOST=${ARTIFACTORY_HOST}
ENV ARTIFACTORY_USERNAME=${ARTIFACTORY_USERNAME}
ENV ARTIFACTORY_PASSWORD=${ARTIFACTORY_PASSWORD}
COPY settings.xml /root/.m2/settings.xml
COPY pom.xml .
COPY src ./src
RUN echo "=== DEBUG: show settings.xml path ===" && \
    ls -la /root/.m2 && \
    echo "=== DEBUG: grep repo host BEFORE replace ===" && \
    grep -nE "artifactory:8081|maven-virtual|mirror|url" /root/.m2/settings.xml || true && \
    echo "=== DEBUG: ARTIFACTORY_HOST=${ARTIFACTORY_HOST} ===" && \
    echo "=== BEFORE ===" && \
    grep -nE "artifactory:8081|maven-virtual|mirror|url" /root/.m2/settings.xml || true && \
    echo "=== APPLY REPLACE ===" && \
    sed -i "s#http://artifactory:8081#http://${ARTIFACTORY_HOST}#g" /root/.m2/settings.xml && \
    echo "=== AFTER ===" && \
    grep -nE "artifactory:8081|maven-virtual|mirror|url" /root/.m2/settings.xml || true && \
    echo "=== DEBUG: curl ping ===" && \
    apk add --no-cache curl >/dev/null 2>&1 || true && \
    curl -s -o /dev/null -w "HTTP=%{http_code}\n" "http://${ARTIFACTORY_HOST}/artifactory/api/system/ping" || true
RUN mvn clean verify
FROM eclipse-temurin:8-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]