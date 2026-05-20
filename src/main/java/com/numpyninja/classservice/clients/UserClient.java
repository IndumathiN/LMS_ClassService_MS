package com.numpyninja.classservice.clients;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import com.numpyninja.classservice.dto.UserDto;
import com.numpyninja.classservice.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class UserClient {

    private final WebClient webClient;
    
    private static final Logger logger = LoggerFactory.getLogger(UserClient.class);
    
    // Use the Service Name (for Eureka/LoadBalancer) or localhost
    private static final String BASE_URL = "http://LMS";

    
 // ✅ Returns boolean properly - no exception swallowing
    public boolean existsById(String userId) {
    	
    	logger.info("Calling User service with userId={}", userId);
    	
    	if (userId == null ){
            logger.warn("One or more query params are null → userId={}",userId);
        } 
        try {
            Boolean exists = webClient
            	.get()
               // .uri(BASE_URL + "/lms/users/{id}/exists", userId)
            	.uri(uriBuilder -> uriBuilder
                        // The uri builder will append /batches/batchId/{id} to the BASE_URL
                        		.scheme("http")
                        		.host("LMS")
                        		.path("/lms/users/{id}/exists")            		
                        		.build(userId)
                	)                        
                .retrieve()
                .onStatus(status -> status.is4xxClientError(),
                    response -> Mono.just(ResponseEntity.notFound().build())
                        .then(Mono.empty()))  
                .bodyToMono(new ParameterizedTypeReference<Boolean>() {})
                .doOnNext(res -> logger.info("Response received: {}", res))
                .doOnError(err -> logger.error("Error calling User Service /existsById", err))
                
                .blockOptional()             // ✅ returns Optional<Boolean>
                .orElse(false);              // ✅ returns false if empty/404
            return Boolean.TRUE.equals(exists);
        } catch (Exception e) {
            return false;                    // ✅ returns false on any error
        }
    }

    // replaces: userRepository.findById(userId)
    public UserDto findById(String userId) {
        return webClient
        	.get()
           // .uri(BASE_URL + "/lms/users/{id}", userId)
        	.uri(uriBuilder -> uriBuilder
                    // The uri builder will append /batches/batchId/{id} to the BASE_URL
                    		.scheme("http")
                    		.host("LMS")
                    		.path("/lms/users/{id}")            		
                    		.build(userId)
            	)                        
            .retrieve()
           
            .onStatus(status -> status.is4xxClientError(),
                response -> Mono.error(
                    new ResourceNotFoundException("User", "ID", userId)))
            .bodyToMono(UserDto.class)
            .block();
    }
    
 
}
