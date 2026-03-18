package com.springcloudstream.producer.SpringCloudStreamProducer.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {

	@Bean
	public NewTopic createLocationTopic() {
		return new NewTopic("location-topic", 3, (short) 1);
	}
	
	@Bean
	public NewTopic createRiderStatusTopic() {
		return new NewTopic("rider-status-topic", 2, (short) 1);
	}
}
