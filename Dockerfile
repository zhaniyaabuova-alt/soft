FROM eclipse-temurin:21-jdk
LABEL maintainer="zhaniya"
COPY build/libs/backend.jar backend.jar
ENTRYPOINT ["java","-jar","backend.jar"]