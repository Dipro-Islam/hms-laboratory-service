FROM openjdk:13
LABEL maintainer="shaiful"

ADD target/laboratory-service-0.0.1.jar laboratory-service-0.0.1.jar
ENTRYPOINT ["java","-jar","laboratory-service-0.0.1.jar"]


# docker build -t shaiful365/laboratory-service-0.0.1 .
