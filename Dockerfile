# ---------- Etapa 1: compilar (imagen con el JDK completo) ----------
FROM eclipse-temurin:21-jdk AS compilacion
WORKDIR /app
 
# Primero solo lo necesario para descargar dependencias: esta capa se reutiliza
# mientras pom.xml no cambie, y la reconstrucción es mucho más rápida
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
RUN chmod +x mvnw && ./mvnw -q dependency:go-offline
 
# Ahora el código, y se construye el .jar (sin pruebas: aquí no hay base de datos)
COPY src/ src/
RUN ./mvnw -q -DskipTests package
 
# ---------- Etapa 2: ejecutar (imagen liviana, solo el JRE) ----------
FROM eclipse-temurin:21-jre
WORKDIR /app
RUN useradd --system --uid 1001 rutabahia
COPY --from=compilacion /app/target/*.jar app.jar
USER rutabahia
EXPOSE 8080
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "app.jar"]