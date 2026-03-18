package com.springcloudstream.producer.SpringCloudStreamProducer.Function;

import java.util.Random;
import java.util.function.Supplier;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.util.MimeTypeUtils;

import com.shared.models.RiderLocation;

@Configuration
public class SpringCloudStreamProducerForKafka {

	@Bean
	public Supplier<RiderLocation> sendLiveLocation(){
		return () -> {
			int random = new Random().nextInt(10);
			RiderLocation loc = new RiderLocation("Rider"+ random, 87.62, 44.10);
			return loc;
		};
	}
	
	
	//Multiple Topics
	
	@Bean
	public Supplier<Message<String>> sendRiderStatus() {
		Random random = new Random();
		return () -> {
			String riderId = "Rider" + random.nextInt(20);
			String status = random.nextBoolean() ? "ride started" : "ride completed";
			System.out.println("Sending: " + status);
			return MessageBuilder.withPayload(riderId + " : " + status).setHeader(KafkaHeaders.KEY, riderId.getBytes())
					.setHeader(MessageHeaders.CONTENT_TYPE, MimeTypeUtils.TEXT_PLAIN).build();
		};
	}
	 
	
	/*@Bean
	public Supplier<String> sendRiderStatus() {
	    Random random = new Random();
	    return () -> {
	        String riderId = "Rider" + random.nextInt(20);
	        String status = random.nextBoolean() ? "ride started" : "ride completed";
	        String message = riderId + " : " + status;
	        System.out.println("Sending: " + message);
	        return message;
	    };
	}*/
}
