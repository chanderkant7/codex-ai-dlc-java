FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

RUN addgroup -S app && adduser -S app -G app

COPY target/items-api-0.0.1-SNAPSHOT.jar /app/items-api.jar

USER app
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/items-api.jar"]
