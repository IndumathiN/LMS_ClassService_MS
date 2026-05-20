package com.numpyninja.classservice.config;



import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.WebClient;

import com.numpyninja.classservice.context.RequestHeaderContext;

@Configuration
public class WebClientConfig {

    @Bean
    @LoadBalanced // Essential for "http://BATCH-SERVICE" to work
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }

       

    @Bean
    public WebClient webClient(WebClient.Builder builder, RequestHeaderContext context) {

        return builder
            .filter((request, next) -> {

            	 // ✅ ADD LOG HERE (BEFORE building request)
                System.out.println("➡️ Outgoing Authorization: " +
                    (context.get() != null
                        ? context.get().getFirst(HttpHeaders.AUTHORIZATION)
                        : "NULL"));
            	
                HttpHeaders incoming = context.get();

                String token = (incoming != null)
                        ? incoming.getFirst(HttpHeaders.AUTHORIZATION)
                        : null;

                ClientRequest filtered = ClientRequest.from(request)
                    .header(HttpHeaders.AUTHORIZATION,
                            token != null ? token : "")
                    .build();

                return next.exchange(filtered);
        		})
               
            .build();
    }
    
}