package com.example.kafkademo.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class FirstConsumer {
    @Autowired
    private KafkaTemplate<String,String> ktt;
    
    @KafkaListener(topics="mytopic",groupId="mygroup")
    public void listenMsg(String msg) {
        // Process the received message
    	
        System.out.println("Received message: " + msg);
        ktt.send("modis","XXXXXXX"+msg);
    }
}
