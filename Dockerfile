FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

COPY target/springboot-jaeger-0.0.1-SNAPSHOT.jar app.jar
COPY opentelemetry-javaagent.jar otel.jar

EXPOSE 8080

ENTRYPOINT ["java", \
  "-javaagent:/app/otel.jar", \
  "-Dotel.service.name=springboot-jaeger", \
  "-Dotel.traces.exporter=otlp", \
  "-Dotel.metrics.exporter=none", \
  "-Dotel.exporter.otlp.endpoint=http://jaeger:4317", \
  "-Dotel.exporter.otlp.protocol=grpc", \
  "-jar", "/app/app.jar"]

