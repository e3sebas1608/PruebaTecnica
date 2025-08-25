# 1. Imagen base: usamos OpenJDK 17
FROM openjdk:17-jdk-slim

# 2. Directorio dentro del contenedor
WORKDIR /app

# 3. Copiar el archivo jar generado por Maven
COPY target/microservicio-0.0.1-SNAPSHOT.jar app.jar

# 4. Puerto que exponemos
EXPOSE 8080

# 5. Comando para ejecutar la app
ENTRYPOINT ["java","-jar","app.jar"]
