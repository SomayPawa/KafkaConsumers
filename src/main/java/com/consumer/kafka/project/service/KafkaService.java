package com.consumer.kafka.project.service;

import com.consumer.kafka.project.model.Course;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    private String message;

    @KafkaListener(topics = "SomayRealTopic",groupId = "Somay")
    public void consume(Course course){
        message = course+" Got the data from kafka topic";
        System.out.println(message);
    }

    public String getMessage(){
        return message;
    }
}
