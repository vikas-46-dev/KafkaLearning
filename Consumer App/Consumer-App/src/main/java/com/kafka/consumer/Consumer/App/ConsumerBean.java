package com.kafka.consumer.Consumer.App;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ConsumerBean {

	@KafkaListener(topics = "my-topic", groupId = "group1")
	public void listen(String msg)
	{
		System.out.println(" from listen " +msg);		
	}
	
	@KafkaListener(topics = "my-topic", groupId = "group1")
	public void listen1(String msg)
	{
		System.out.println("from listen1 " +msg);
	}
}
