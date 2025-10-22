package com.celada.spring_rabbitmq;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.messaging.handler.annotation.Payload;

import java.util.List;
import java.util.Map;

@SpringBootApplication
public class SpringRabbitmqApplication implements CommandLineRunner {

    private static final String FANOUT_EXCHANGE_NAME = "fanout.exchange";
    private static final String TOPIC_EXCHANGE_NAME = "topicExchangeName";
    private static final String ROUTING_KEY_USER_IMPORTANT_WARN = "*.important.*";
    private static final String ROUTING_KEY_USER_IMPORTANT_ERROR = "#.error";
    private static final String FANOUT_QUEUE_1_NAME = "fanout.queue1";
    private static final String FANOUT_QUEUE_2_NAME = "fanout.queue2";
    private static final String TOPIC_QUEUE_1_NAME = "topicQueue1Name";
    private static final String TOPIC_QUEUE_2_NAME = "topicQueue2Name";
    private static final String BINDING_PATTERN_IMPORTANT = "*.important.*";
    private static final String BINDING_PATTERN_ERROR = "#.error";

    private static final String DATA_EXCHANGE_NAME = "data.exchange";
    private static final String DATA_QUEUE_NAME = "data.queue";
    private static final String DATA_ROUTING_KEY = "data.routing.key";

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public static void main(String[] args) {
        SpringApplication.run(SpringRabbitmqApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        sendMessages();
    }

    private void sendMessages() {
        String message = " payload is broadcast";

        rabbitTemplate.convertAndSend(FANOUT_EXCHANGE_NAME, "", "fanout" + message);
        rabbitTemplate.convertAndSend(TOPIC_EXCHANGE_NAME, ROUTING_KEY_USER_IMPORTANT_WARN,
                "topic important warn" + message);
        rabbitTemplate.convertAndSend(TOPIC_EXCHANGE_NAME, ROUTING_KEY_USER_IMPORTANT_ERROR,
                "topic important error" + message);

        TestDTO dto = new TestDTO();
        dto.setText("test");
        dto.setNumber(1);
        dto.setHasSomething(true);
        dto.setList(List.of("test", "test2"));
        dto.setMap(Map.of("test", "test2"));

        rabbitTemplate.convertAndSend(DATA_EXCHANGE_NAME, DATA_ROUTING_KEY, dto);
    }

    @RabbitListener(queues = {FANOUT_QUEUE_1_NAME})
    public void receiveMessageFromFanout1(String message) {
        System.out.println("Received fanout 1 message: " + message);
    }

    @RabbitListener(queues = {FANOUT_QUEUE_2_NAME})
    public void receiveMessageFromFanout2(String message) {
        System.out.println("Received fanout 2 message: " + message);
    }

    @RabbitListener(queues = {TOPIC_QUEUE_1_NAME})
    public void receiveMessageFromTopic1(String message) {
        System.out.println("Received topic 1 (" + BINDING_PATTERN_IMPORTANT + ") message: " + message);
    }

    @RabbitListener(queues = {TOPIC_QUEUE_2_NAME})
    public void receiveMessageFromTopic2(String message) {
        System.out.println("Received topic 2 (" + BINDING_PATTERN_ERROR + ") message: " + message);
    }

    @RabbitListener(queues = {DATA_QUEUE_NAME})
    public void receivedMessage(@Payload TestDTO dto) {
        System.out.println("Received data message: " + dto);
    }
}
