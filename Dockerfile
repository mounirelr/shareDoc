FROM openjdk:17-oracle

VOLUME /tmp

EXPOSE 8080

COPY target/libraryDoc*.jar app.jar

ENTRYPOINT ["java", "-jar", "/app.jar"]