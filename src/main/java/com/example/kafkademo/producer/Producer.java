package com.example.kafkademo.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class Producer {
	@Autowired
	private KafkaTemplate<String, String> kt;
	public void sendMessage(String msg) {
		System.out.println(" Message is " + msg);
		kt.send("mytopic", msg);
	}

}
