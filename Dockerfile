FROM openjdk:26-slim-bullseye
ADD target/rest-demo.jar rest.jar

ENTRYPOINT ["java", "-jar", "/rest.jar"]