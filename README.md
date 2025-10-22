# Spring Boot and RabbitMQ
## RabbitMQ docker
> docker run -d --hostname local-rabbitmq --name rabbitmq -e RABBITMQ_DEFAULT_USER=admin -e RABBITMQ_DEFAULT_PASS=admin -p 5672:5672 -p 15672:15672 rabbitmq:3-management