package com.project.jwtSecurity.security.manager;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.project.jwtSecurity.entity.Client;
import com.project.jwtSecurity.service.ClientService;

import lombok.AllArgsConstructor;


@Component
@AllArgsConstructor
public class CustomAuthenticationManager implements AuthenticationManager
{


    private ClientService clientService;
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException 
    {
    
        Client client = clientService.getClient(authentication.getName());

        if(!bCryptPasswordEncoder.matches(authentication.getCredentials().toString(), client.getPassword()))
        {
            throw new BadCredentialsException("You provided an incorrect password");
        }


        return new UsernamePasswordAuthenticationToken(authentication.getName(), client.getPassword());
    }
}
