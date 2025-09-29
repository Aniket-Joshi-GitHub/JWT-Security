package com.project.jwtSecurity.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.project.jwtSecurity.repository.DataRepository;

import lombok.*;



@AllArgsConstructor
@NoArgsConstructor
@RestController
public class DataController 
{

  
    DataRepository dataRepository;

    @PostMapping("/saveData")
    public ResponseEntity<String> postData()
    {

        return new ResponseEntity<>("File has been uploaded",HttpStatus.OK);
    }

}
