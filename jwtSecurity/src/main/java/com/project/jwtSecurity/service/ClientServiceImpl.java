package com.project.jwtSecurity.service;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.project.jwtSecurity.entity.Client;
import com.project.jwtSecurity.repository.ClientRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ClientServiceImpl implements ClientService
{

   @Autowired
   ClientRepository clientRepository;

   @Autowired
   BCryptPasswordEncoder bCryptPasswordEncoder;

  
   @Override
   public void saveClient(Client client)
    {
      client.setPassword(bCryptPasswordEncoder.encode(client.getPassword()));
      clientRepository.save(client);
   }

   @Override
   public Client getClient(Long id) 
   {
       Optional<Client> client = clientRepository.findById(id);
       return unwrapClient(client, id);
   }

   @Override
   public Client getClient(String username) 
   {
       Optional<Client> client = clientRepository.findByUsername(username);
       return unwrapClient(client, 404L);
   }










   static Client unwrapClient(Optional<Client> entity, Long id)
   {
      if(entity.isPresent()) return entity.get();
      else throw new EntityNotFoundException();
   }


}
