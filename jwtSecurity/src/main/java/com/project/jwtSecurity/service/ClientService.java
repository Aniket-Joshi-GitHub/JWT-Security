package com.project.jwtSecurity.service;

import com.project.jwtSecurity.entity.Client;

public interface ClientService 
{
    void saveClient(Client client);
    Client getClient(Long id);
    Client getClient(String username);

}
