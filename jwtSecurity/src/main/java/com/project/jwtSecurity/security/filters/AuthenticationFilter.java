package com.project.jwtSecurity.security.filters;

import java.io.IOException;
import java.util.Date;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.auth0.jwt.JWT;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.jwtSecurity.entity.Client;
import com.project.jwtSecurity.security.manager.CustomAuthenticationManager;
import com.auth0.jwt.algorithms.Algorithm;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;

// -  /authenticate


@AllArgsConstructor
public class AuthenticationFilter extends UsernamePasswordAuthenticationFilter
{


  private CustomAuthenticationManager authenticationManager;

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response)
           throws AuthenticationException 
    {
      try 
      {
        Client client = new ObjectMapper().readValue(request.getInputStream(), Client.class);
        Authentication authentication = new UsernamePasswordAuthenticationToken(client.getUsername(), client.getPassword());
        
        return authenticationManager.authenticate(authentication);
      } 
      catch (IOException e) 
      {
        throw new RuntimeException();
      }

    }
      // Successful / Unsuccessful
      
    @Override
    protected void unsuccessfulAuthentication(HttpServletRequest request, HttpServletResponse response,
            AuthenticationException failed) throws IOException, ServletException 
            {
       response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
       response.getWriter().write(failed.getMessage());
            response.getWriter().flush();
    }

    @Override
    protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, FilterChain chain,
            Authentication authResult) throws IOException, ServletException 
            {
       String token  = JWT.create()
         .withSubject(authResult.getName())
         .withExpiresAt(new Date(System.currentTimeMillis()+7200000))
         .sign(Algorithm.HMAC512("bQeThWmZq4t7w!z$C&F)J@NcRfUjXn2r5u8x/A?D*G-KaPdSgVkYp3s6v9y$B&E)"));
    
         response.addHeader("Authorization", "Bearer "+token);

        }

  

  
}
