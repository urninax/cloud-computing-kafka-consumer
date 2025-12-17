FROM maven:3.9.6-eclipse-temurin-21 AS builder
WORKDIR /app

COPY pom.xml .
RUN mvn -q -e -B dependency:go-offline

COPY src ./src
RUN mvn -q -e -B package -DskipTests


FROM eclipse-temurin:21-jre-jammy AS runtime
WORKDIR /app

COPY --from=builder /app/target/*.jar app.jar

ENV JAVA_OPTS=""
ENV KAFKA_BOOTSTRAP_SERVER=kafka-service.leaf-image-management-system.svc.cluster.local:9092
ENV KAFKA_MAX_POLL_RECORDS=50
ENV MONGO_URL=mongodb://mongodb-consumer.leaf-image-management-system.svc.cluster.local:27017/imagedbplantconsumer


ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]