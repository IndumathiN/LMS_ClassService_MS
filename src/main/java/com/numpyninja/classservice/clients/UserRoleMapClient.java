package com.numpyninja.classservice.clients;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import com.numpyninja.classservice.dto.UserRoleMapOrgDTO;
import com.numpyninja.classservice.dto.UserRoleProgramBatchMapDto;
import com.numpyninja.classservice.entity.UserRoleMap;
import com.numpyninja.classservice.exception.ResourceNotFoundException;

@Component
@RequiredArgsConstructor
public class UserRoleMapClient {

    private final WebClient.Builder webClientBuilder;
    private static final Logger log = LoggerFactory.getLogger(UserRoleMapClient.class);
    private static final String BASE_URL  = "http://LMS";

    public boolean isUserAdminOrStaff(String userId) {

        List<UserRoleMapOrgDTO> roles = webClientBuilder.build()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("http")
                        .host("LMS")
                        .path("/lms/user-role-maps/validateRole")
                        .queryParam("userId", userId)
                        .queryParam("roleId", "R02")   // exclude student
                        .queryParam("status", "Active")
                        .build())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<UserRoleMapOrgDTO>>() {})
                .block();

        return roles != null && !roles.isEmpty();
    }
    
    
    public boolean validUserExists(String userId, String roleId, String status) {

        log.info("Calling UserRoleMap service /exists with userId={}, roleId={}, status={}", 
                userId, roleId, status);

        if (userId == null || roleId == null || status == null) {
            log.warn("One or more query params are null → userId={}, roleId={}, status={}", 
                    userId, roleId, status);
        }

        Boolean exists = webClientBuilder.build()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("http")
                        .host("LMS")
                        .path("/lms/user-role-maps/exists")
                        .queryParam("userId", userId)
                        .queryParam("roleId", roleId)
                        .queryParam("status", status)
                        .build()
                )
                .retrieve()
                .bodyToMono(Boolean.class)   // ✅ FIX
                .doOnNext(res -> log.info("Response received: {}", res))
                .doOnError(err -> log.error("Error calling UserRoleMap service /exists", err))
                .block();

        return Boolean.TRUE.equals(exists); // safe null handling
    }
    
    
    
    // Find Active Admin Staff Roles
    /*public List<UserRoleMapOrgDTO> findValidRole(String userId, String roleId, String status) {

        log.info("Calling UserRoleMap service /search with userId={}, roleId={}, status={}", 
                userId, roleId, status);

        if (userId == null || roleId == null || status == null) {
            log.warn("One or more query params are null → userId={}, roleId={}, status={}", 
                    userId, roleId, status);
        }

        return webClientBuilder.build()
                .get()
                .uri(uriBuilder -> {
                    URI uri = uriBuilder
                            .scheme("http")
                            .host("LMS")
                            .path("/lms/user-role-maps/search")
                            .queryParam("userId", userId)
                            .queryParam("roleId", roleId)
                            .queryParam("status", status)
                            .build();

                    log.info("Final URI: {}", uri);
                    return uri;
                })
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<UserRoleMapOrgDTO>>() {})
                .doOnNext(res -> log.info("Response received: {}", res))
                .doOnError(err -> log.error("Error calling UserRoleMap service /search", err))
                .block();
    }    */
  

    /*public List<UserRoleMapDTO> findActiveAdminStaffRoles(String userId) {
        return webClientBuilder.build()
        	.get()
            .uri("/userRoleProgramBatchMap/user/{userId}/active-staff", userId)
            .retrieve()
            .bodyToFlux(new ParameterizedTypeReference<UserRoleMapDTO>() {})  // ✅
            .collectList()
            .block();
    }*/
    
 // replaces: userRoleMapRepository
    //           .findUserRoleMapByUser_UserIdAndRole_RoleIdNotAndUserRoleStatusEqualsIgnoreCase()
    // used in: createAssignment(), updateAssignment()
    public List<UserRoleMapOrgDTO> findActiveAdminStaffRoles(String userId) {
        try {
            return webClientBuilder.build()
            	.get()
                .uri(uriBuilder -> uriBuilder
                    .path("/user-role-maps/findValidRole")
                    .queryParam("userId", userId)
                    .queryParam("roleId", "R03")
                    .queryParam("status", "Active")
                    .build())
                .retrieve()
                .bodyToFlux(new ParameterizedTypeReference<UserRoleMapOrgDTO>() {})
                .collectList()
                .block();
        } catch (Exception e) {
            throw new ResourceNotFoundException("User", "Role(Admin/Staff)", userId);
        }
    }
}
