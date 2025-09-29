package com.project.jwtSecurity.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.project.jwtSecurity.entity.Client;
import com.project.jwtSecurity.service.ClientService;

import lombok.AllArgsConstructor;


@AllArgsConstructor
@RestController
public class ClientController 
{

    ClientService clientService;


    @PostMapping("/signUp")
    public ResponseEntity<HttpStatus> postClient(@RequestBody Client client)
    {
        clientService.saveClient(client);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/getToken")
     public ResponseEntity<String> postClient()
    {
        return new ResponseEntity<>("You have been authorized",HttpStatus.OK);
    } 
}
