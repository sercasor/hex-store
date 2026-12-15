# hex-store
Java Spring Boot project used to practice hexagonal arquitecture along microservices arquitecture and Kafka as message broker. This is an opinionated project that attempts to put everything together so it's open for discussion.



# Deployment

Prerequisites: the following programs must be installed:
- Docker
- Docker compose
- JDK 17 or higher
- Maven

Copy the contents of .env.example to .env and replace the values with your own before executing  docker compose up. To do that, change directory to where the docker-compose.yaml is. When the containers are up, change directory again to where the pom.xml is and execute mvn spring-boot:run. (if you didn't change anything both files should be in the same directory)


# MYSQL 

**remember, to connect to MYSQL CLI Docker containers and Springboot must be running with no errors that stops the execution**
to connect to MySQL CLI In Ubuntu 24.04.5 LTS you can do so using the command below:

sudo docker exec -it mysqldb mysql -u root -p -h 127.0.0.1 -P 3306

