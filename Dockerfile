FROM eclipse-temurin:21-jdk
ADD target/springboot-mongo-docker.jar springboot-mongo-docker.jar
ENTRYPOINT ["java","-jar","springboot-mongo-docker.jar"]