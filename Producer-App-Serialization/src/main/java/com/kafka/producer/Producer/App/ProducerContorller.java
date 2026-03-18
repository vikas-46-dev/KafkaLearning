package com.kafka.producer.Producer.App;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kafka.producer.Producer.App.Entity.RiderLocation;


@RestController
@RequestMapping("/producer")
public class ProducerContorller {
	
	KafkaTemplate<String, RiderLocation> kafkaTemplate;
	
	public ProducerContorller(KafkaTemplate<String, RiderLocation> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}

	@PostMapping("/liveLocation")
	public String postMsg(@RequestBody RiderLocation location) {
		//RiderLocation location = new RiderLocation("Rider212", 77.87, 12.90);
		kafkaTemplate.send("live-location-topic" ,location);
		return "Live Location Updated, Location  = "+location;
	}
	
}
