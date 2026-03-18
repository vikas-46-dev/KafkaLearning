package com.kafka.consumer.Consumer.App;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.kafka.consumer.Consumer.App.Entity.RiderLocation;

@Component
public class ConsumerBean {

	@KafkaListener(topics = "live-location-topic", groupId = "location-1-group")
	public void listen1(RiderLocation rlocation)
	{
		System.out.println("Rider " +rlocation.getRiderId() +" is at " +rlocation.getLatitude() +" | "+rlocation.getLongitude());
	}
}
