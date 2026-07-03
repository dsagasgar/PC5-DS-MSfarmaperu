FROM eclipse-temurin:21-jre-alpine
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar
EXPOSE 8082
ENV JAVA_OPTS="-Xmx300m -Xss512k"
ENTRYPOINT ["sh", "-c", "sleep 20 && java $JAVA_OPTS -jar /app.jar"]
#ENTRYPOINT ["java","-jar","/app.jar"]