package com.training.demo.client;

import java.io.IOException;

import org.jboss.logging.MDC;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;

import com.training.demo.config.CorrelationIdFilter;

public class CorrelationIdInterceptor implements ClientHttpRequestInterceptor  {
	
		@Override
	    public ClientHttpResponse intercept(
	            HttpRequest request,
	            byte[] body,
	            ClientHttpRequestExecution execution) throws IOException {

			Object correlationIdValue = MDC.get(CorrelationIdFilter.MDC_KEY);

			String correlationId = correlationIdValue != null
			        ? correlationIdValue.toString()
			        : null;
	        if (correlationId != null) {
	            request.getHeaders().set(
	                    CorrelationIdFilter.HEADER,
	                    correlationId);
	        }

	        return execution.execute(request, body);
	    }

}
