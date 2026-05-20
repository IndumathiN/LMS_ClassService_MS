package com.numpyninja.classservice.security.jwt;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.numpyninja.classservice.security.UserDetailsImpl;
//import com.numpyninja.classservice.services.UserServices;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserCache;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

@Slf4j
@Component
public class AuthTokenFilter extends OncePerRequestFilter {
	
	@Autowired
	private JwtUtils jwtUtils;
	// @Autowired
	// private UserServices userServices;
	@Autowired
	private UserCache userCache;

	private static final Logger customLogger = LoggerFactory.getLogger(AuthTokenFilter.class);
//    /**
//     * This method filters each incoming request and validates the JWT token.
//     * If the token is valid, it sets the user authentication in the Spring Security context.
//     * @param request the HTTP servlet request
//     * @param response the HTTP servlet response
//     * @param filterChain the filter chain
//     * @throws ServletException if a servlet-related error occurs
//     * @throws IOException if I/O-related error occurs
//     */
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
//            throws ServletException, IOException {
//        try {
//            String jwt = parseJwt(request);
//            if (jwt != null && jwtUtils.validateJwtToken(jwt)) {
//                String userLoginEMail = jwtUtils.getUserNameFromJwtToken(jwt);
//                UserDetails userDetails = userCache.getUserFromCache(userLoginEMail);
//                if ( userDetails == null ){
//                    userDetails = userServices.loadUserByUsername(userLoginEMail);
//                }
//                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
//                        userDetails, null, userDetails.getAuthorities());
//                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//
//                SecurityContextHolder.getContext().setAuthentication(authentication);
//                customLogger.info("User authentication set successfully for user: {}", userDetails.getUsername());
//            }
//        } catch (Exception e) {
//            customLogger.error("Error occurred while setting user authentication: {}", e.getMessage());
//        }
//
//        filterChain.doFilter(request, response);
//    }
//    /**
//     * This method parses the JWT token from the request header.
//     * @param request the HTTP servlet request
//     * @return the JWT token if present, or null otherwise
//     */
//    private String parseJwt(HttpServletRequest request) {
//        String headerAuth = request.getHeader("Authorization");
//        log.info("Authorization header {} :",headerAuth);
//        if (StringUtils.hasText(headerAuth) && headerAuth.startsWith("Bearer ")) {
//            return headerAuth.substring(7);
//        }
//
//        return null;
//    }
//    
//    

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		try {
			String seriUserDets = request.getHeader("userdetails");
			System.out.println("Auth Header = " + request.getHeader("Authorization"));

			System.out.println("Userdetails : "+request.getHeader("UserDetails"));
			System.out.println("Method: " + request.getMethod());
			System.out.println("URI: " + request.getRequestURI());
			System.out.println("URL: " + request.getRequestURL());
			System.out.println("Context Path: " + request.getContextPath());
			System.out.println("Query String: " + request.getQueryString());
			System.out.println("Remote Addr: " + request.getRemoteAddr());
			System.out.println("Header Auth: " + request.getHeader("Authorization"));
			Enumeration<String> headerNames = request.getHeaderNames();
			System.out.println("=====================================");
			while (headerNames.hasMoreElements()) {
				String header = headerNames.nextElement();
				System.out.println(header + " : " + request.getHeader(header));
			}
			System.out.println("=====================================");
			if (StringUtils.hasText(seriUserDets)) {
				UserDetails userDetails = parseUserDetails(seriUserDets);
				UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
						userDetails, null, userDetails.getAuthorities());
				authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				System.out.println(authentication);
				SecurityContextHolder.getContext().setAuthentication(authentication);
				customLogger.info("User authentication set successfully for user: {}", userDetails.getUsername());
			}
		} catch (Exception e) {
			customLogger.error("Error occurred while setting user authentication: {}", e.getMessage());
		}
		filterChain.doFilter(request, response);
	}

	private UserDetails parseUserDetails(String encodedseriUserDets) throws JsonProcessingException, IOException {
		String userDetsjson = new String(Base64.getUrlDecoder().decode(encodedseriUserDets), StandardCharsets.UTF_8);
		Map<String, Object> userDetailsMap = new ObjectMapper().readValue(userDetsjson, Map.class);
		String userId = (String) userDetailsMap.get("userId");
		String username = (String) userDetailsMap.get("username");
		String password = (String) userDetailsMap.get("password");

		List<GrantedAuthority> authorities = new ArrayList<>();
		List<Map<String, Object>> authoritiesList = (List<Map<String, Object>>) userDetailsMap.get("authorities");
		for (Map<String, Object> authorityEntry : authoritiesList) {
			String authority = (String) authorityEntry.get("authority");
			authorities.add(new SimpleGrantedAuthority(authority));
		}

		return new UserDetailsImpl(userId, username, authorities);
	}

}