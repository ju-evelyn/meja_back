# Etapa 1: Construir o JAR
FROM gradle:7.5-jdk17 AS build
WORKDIR /meja_back
COPY . .
RUN gradle clean build --no-daemon

# Etapa 2: Executar a aplicação
FROM openjdk:17-jdk-slim
WORKDIR /meja_back
ENV HOST 0.0.0.0
COPY --from=build /meja_back/build/libs/*.jar /meja_back/
EXPOSE 8080
ENV PORT 8080
ENV SPRING_APPLICATION_NAME=meja_back
ENTRYPOINT ["java", "-jar", "/meja_back/meja_back-0.0.1-SNAPSHOT.jar"]
