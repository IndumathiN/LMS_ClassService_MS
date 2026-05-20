package com.numpyninja.classservice.clients;

import java.util.Optional;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import com.numpyninja.classservice.entity.UserLogin;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class UserLoginClient {

	private final WebClient webClient;
	
	private static final String BASE_URL = "http://USERLOGIN-SERVICE";
	
	public Optional<UserLogin> findByUserUserId(String userId) {

	    UserLogin response = webClient
	            .get()
	            .uri(uriBuilder -> uriBuilder
	                    .path(BASE_URL + "/user-login/by-user")
	                    .queryParam("userId", userId)
	                    .build())
	            .retrieve()
	            .bodyToMono(UserLogin.class)
	            .onErrorResume(ex -> Mono.empty())
	            .block();

	    return Optional.ofNullable(response);
	}
}