package com.kafka.producer.Producer.App;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/producer")
public class ProducerContorller {
	
	KafkaTemplate<String, String> kafkaTemplate;
	
	public ProducerContorller(KafkaTemplate<String, String> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}

	@PostMapping("/post")
	public String postMsg(@RequestParam String msg, @RequestParam(required = false) String key) {
		kafkaTemplate.send("my-topic",key,msg);
		return "Message published with key= "+key +" msg = "+msg;
	}
	
}
