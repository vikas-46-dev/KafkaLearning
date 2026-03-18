package com.springcloudstream.consumer.SpringCloudStreamConsumer.Function;

import java.util.function.Consumer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.shared.models.RiderLocation;

@Configuration
public class SpringCloudStremConsumerForKafka {

	@Bean
	public Consumer<RiderLocation> consumerRiderLiveLocation(){
		return (rl) -> {
			System.out.println("Received Rider "+rl.getRiderId() +" & is at latitude "+rl.getLatitude() +" & latitude at "+rl.getLongitude());
		};
	}
	
	@Bean
	public Consumer<String> consumerRideStatus(){
		return (status) -> {
			System.out.println("Ride Status() --> " +status);
		};
	}
}
