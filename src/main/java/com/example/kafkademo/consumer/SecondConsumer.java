package com.example.kafkademo.consumer;




import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class SecondConsumer {
  
    
    @KafkaListener(topics="modis",groupId="urgroup")
    public void listenMsg(String msg) {
        // Process the received message
    	
        System.out.println(" Final modified Received message: " + msg);
        
    }
}
