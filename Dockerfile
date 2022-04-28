# For Java 11
FROM openjdk:11
LABEL maintainer="shaiful"

ADD target/lis-service-0.0.1.jar lis-service-0.0.1.jar
ENTRYPOINT ["java","-jar","lis-service-0.0.1.jar"]


# docker build -t shaiful365/lis-service-0.0.1 .
