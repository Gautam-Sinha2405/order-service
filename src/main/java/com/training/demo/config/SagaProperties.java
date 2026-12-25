package com.training.demo.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ConfigurationProperties(prefix = "saga")
public class SagaProperties {
	
	  private Recovery recovery;

	    @Getter
	    @Setter
	    @NoArgsConstructor
	    @AllArgsConstructor
	    public static class Recovery {

	        private long fixedDelayMs;

	        private Duration stuckAfter;

	    }
	

}
