FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY . .
RUN chmod +x mvnw && sed -i 's/\r$//' mvnw
RUN ./mvnw clean package -DskipTests -q
EXPOSE 8080
CMD ["java", "-jar", "target/portfolio-backend-1.0.0.jar"]
