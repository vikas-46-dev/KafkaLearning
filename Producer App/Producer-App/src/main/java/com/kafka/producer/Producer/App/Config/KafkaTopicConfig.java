package com.kafka.producer.Producer.App.Config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {

	@Bean
	public NewTopic createNewTopic () {
		return new NewTopic("inventory-check-topic", 3, (short)1);
	}
}
