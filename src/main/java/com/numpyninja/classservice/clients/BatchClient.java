package com.numpyninja.classservice.clients;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import com.numpyninja.classservice.entity.Batch;
import com.numpyninja.classservice.dto.UserRoleMapDTO;
import com.numpyninja.classservice.dto.UserRoleProgramBatchMapDto;
import com.numpyninja.classservice.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;



@Component
@RequiredArgsConstructor
public class BatchClient {
	
	private static final Logger logger = LoggerFactory.getLogger(BatchClient.class);
	
    private final WebClient webClient;

    // Use the Service Name (for Eureka/LoadBalancer) or localhost
    private static final String BASE_URL = "http://LMS";

    public Batch findById(Integer batchId) {
    	
    	
    	System.out.println("➡️ Calling Batch Service for batchId: " + batchId);
    	
    	return webClient
            .get()
            .uri(uriBuilder -> uriBuilder
            // The uri builder will append /batches/batchId/{id} to the BASE_URL
            		.scheme("http")
            		.host("LMS")
            		.path("/lms/batches/batchId/{batchId}")            		
            		.build(batchId)
            	)
            .retrieve()
            .onStatus(status -> status.is4xxClientError(), clientResponse -> {
                System.out.println("❌ 4xx error received for batchId: " + batchId);
                return Mono.error(new ResourceNotFoundException("Batch", "ID", batchId));
            })
            .onStatus(status -> status.is5xxServerError(), clientResponse -> {
                System.out.println("❌ 5xx error received for batchId: " + batchId);
                return Mono.error(new RuntimeException("Batch service server error"));
            })
            .onStatus(status -> status.is4xxClientError(),
                response -> Mono.error(
                    new ResourceNotFoundException("Batch", "ID", batchId)))
            .bodyToMono(Batch.class) // Simplified if not using complex Generics
            .block(); // Synchronous call
        
       
    }
}