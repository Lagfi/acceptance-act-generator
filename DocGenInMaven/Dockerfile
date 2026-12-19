FROM eclipse-temurin:26-jre
WORKDIR /app
COPY target/DocGenInMaven-1.0-SNAPSHOT-shaded.jar .
COPY db_positions ./db_positions
EXPOSE 9090
CMD ["app.jar"]