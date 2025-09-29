package com.project.jwtSecurity.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

import com.project.jwtSecurity.security.filters.AuthenticationFilter;
import com.project.jwtSecurity.security.filters.ExceptionHandlerFilter;
import com.project.jwtSecurity.security.filters.JWTAuthorizationilter;
import com.project.jwtSecurity.security.manager.CustomAuthenticationManager;

import lombok.AllArgsConstructor;

import org.springframework.security.config.Customizer;

@Configuration
@AllArgsConstructor
public class SecurityConfiguration 
{

    CustomAuthenticationManager customAuthenticationManager;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception 
	{

        AuthenticationFilter authenticationFilter = new AuthenticationFilter(customAuthenticationManager);
        authenticationFilter.setFilterProcessesUrl("/authenticate");

        http
        .csrf(csrf -> csrf.disable())
        .headers(headers -> headers.frameOptions(Customizer.withDefaults()).disable()) 
        .authorizeHttpRequests(authorizeRequests -> authorizeRequests
			.requestMatchers("/h2-console/**").permitAll()
		    .requestMatchers("/signUp").permitAll()
            .anyRequest().authenticated())
        .addFilterBefore(new ExceptionHandlerFilter(),AuthenticationFilter.class)
        .addFilter(authenticationFilter)  
        .addFilterAfter(new JWTAuthorizationilter(), AuthenticationFilter.class)
			
       
        .sessionManagement(sessionManagement -> sessionManagement.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

       
			return http.build();
    }


}


