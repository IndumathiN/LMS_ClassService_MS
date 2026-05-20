package com.numpyninja.classservice.clients;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import com.numpyninja.classservice.dto.UserRoleProgramBatchMapDto;
import java.util.Collections;
import java.util.List;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class UserRoleProgBatchMapClient {

    private final WebClient webClient;

    private static final String BASE_URL = "http://userRoleProgramBatchMap";

    public boolean isStaffOrAdmin(String userId) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                		.scheme("http")
                        .host("LMS")                         
                        .path(BASE_URL + "/validate-role")
                        .queryParam("userId", userId)
                        .queryParam("excludeRole", "R02")
                        .queryParam("status", "Active")
                        .build())
                .retrieve()
                .bodyToMono(Boolean.class)
                .block();
    }

    public List<UserRoleProgramBatchMapDto> findByUserId(String userId) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                		.scheme("http")
                        .host("LMS")   
                        .path("/lms")
                        .queryParam("userId", userId)
                        .build())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<UserRoleProgramBatchMapDto>>() {})
                .blockOptional()
                .orElse(Collections.emptyList());
    }

    public List<UserRoleProgramBatchMapDto> findByBatchId(Integer batchId) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                		.scheme("http")
                        .host("LMS")   
                        .path("/lms/by-batch")
                        .queryParam("batchId", batchId)
                        .build())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<UserRoleProgramBatchMapDto>>() {})
                .blockOptional()
                .orElse(Collections.emptyList());
    }
    
   /* public List<UserRoleProgramBatchMapDto> findBatchByUserId(String userId) {
        return webClient.get()
            .uri(BASE_URL + "/{userId}", userId)
            .retrieve()
            .bodyToFlux(new ParameterizedTypeReference<UserRoleProgramBatchMapDto>() {})  // ✅
            .collectList()
            .block();
    }*/
}