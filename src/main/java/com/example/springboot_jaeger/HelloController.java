package com.example.springboot_jaeger;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.Tracer;
import io.opentelemetry.api.GlobalOpenTelemetry;
@RestController
public class HelloController {
	 private final Tracer tracer =
		        GlobalOpenTelemetry.getTracer("demo-tracer");
	
	@GetMapping("/hello")
	public String hello() {
		 Span span = tracer.spanBuilder("business-logic")
	                .setAttribute("feature", "hello-endpoint")
	                .startSpan();

	        try {
	            
	            return "hello";
	        } finally {
	            span.end();
	        }
		
	}
	
}
