package com.school.school_management.kafka;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {

    @KafkaListener(topics = "${app.kafka.topic}", groupId = "school-group")
    public void listen(String message){
        System.out.println("Kafka received: " + message);
    }



}
