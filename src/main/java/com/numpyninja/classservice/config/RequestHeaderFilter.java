package com.numpyninja.classservice.config;

import com.numpyninja.classservice.context.RequestHeaderContext;

import reactor.core.publisher.Mono;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;


@Component
public class RequestHeaderFilter extends OncePerRequestFilter {

    private final RequestHeaderContext context;

    public RequestHeaderFilter(RequestHeaderContext context) {
        this.context = context;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);

        HttpHeaders headers = new HttpHeaders();
        if (authHeader != null) {
            headers.add(HttpHeaders.AUTHORIZATION, authHeader);
        }

        context.set(headers);

        try {
            filterChain.doFilter(request, response);
        } finally {
            context.clear();
        }
    }
}
