package com.springcloud.demo.leapOrNotViaSpringCloudFunctions.UtilityClass;

import java.util.function.Function;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LeapOrNot {

	@Bean
	public Function<String,Boolean> isLeap(){
		return yearStr -> {
			Long year = Long.parseLong(yearStr);
		 return (year%4==0) && ( year%100 != 0 || year % 400 ==0 );
		};
	}
	
	@Bean
	public Function<String,String> toUpper(){
		return s->s.toUpperCase();
	}
}
