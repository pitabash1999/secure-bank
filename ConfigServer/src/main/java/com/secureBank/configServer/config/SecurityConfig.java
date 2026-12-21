package com.secureBank.configServer.config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Component;

@Component
public class SecurityConfig {
	
	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		
		http
		.csrf(csrf -> csrf.disable())
		.authorizeHttpRequests(request->
		
			request.anyRequest().authenticated()
		
				)
		.httpBasic(Customizer.withDefaults());
		
		return http.build();
	}

}
