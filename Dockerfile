# 本地先执行 ./mvnw -DskipTests package 生成 jar
# 然后 docker build -t lab-reservation:0.1 .
# 完整的多阶段构建版本见 Dockerfile.multistage

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
