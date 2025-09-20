package com.school.school_management.kafka;
import org.springframework.stereotype.Service;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.beans.factory.annotation.Value;


@Service
public class ProducerService {
    private final KafkaTemplate<String,Object> kafka;
    @Value("${app.kafka.topic}") private String topic;
    public ProducerService(KafkaTemplate<String,Object> kafka){ this.kafka = kafka; }
    public void publish(String key, Object payload){ kafka.send(topic, key, payload); }


}
