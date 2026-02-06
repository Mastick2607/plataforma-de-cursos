# Etapa 1: Build
FROM maven:3.9.4-eclipse-temurin-17-alpine AS build
WORKDIR /app

# 1. Copiar el POM PADRE (Esencial para herencia de versiones)
COPY pom.xml .

# 2. Copiar y preparar el módulo SHARED
# (Copiamos pom y src para poder hacer 'install' en el repo local de la imagen)
COPY microservice-shared-events/pom.xml microservice-shared-events/
COPY microservice-shared-events/src microservice-shared-events/src
RUN mvn -f microservice-shared-events/pom.xml clean install -DskipTests

# 3. Preparar el MICROSERVICIO específico (ej: Student)
# Ajusta el nombre de la carpeta según corresponda
COPY microservice-enrollment/pom.xml microservice-enrollment/
COPY microservice-enrollment/src microservice-enrollment/src

# Compilar el microservicio
# Usamos -pl (project list) y -am (also make) para asegurar que compile dependencias internas
RUN mvn clean package -DskipTests -pl microservice-enrollment -am

# Etapa 2: Runtime
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Copiamos el jar resultante
COPY --from=build /app/microservice-enrollment/target/*.jar app.jar

ENV JAVA_OPTS="-Xms256m -Xmx400m"
EXPOSE 8083

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]