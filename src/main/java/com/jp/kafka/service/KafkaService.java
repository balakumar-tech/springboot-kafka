package com.jp.kafka.service;

import com.jp.kafka.model.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    @Autowired
    private KafkaTemplate<String, Course> kafkaTemplate;
    private String message;

    public String sendMessage(Course course) {

        kafkaTemplate.send("topic1", "course",  course);
        return "Message sent to Kafka server";
    }

    @KafkaListener(topics="topic1", groupId = "topic1-group1")
    public void consume(Course course) {
        message = course.toString() + ": Message received via Kafka Topic - Topic1";
        System.out.println(message);
    }

    public String getMessage() {
        return this.message;
    }
}
