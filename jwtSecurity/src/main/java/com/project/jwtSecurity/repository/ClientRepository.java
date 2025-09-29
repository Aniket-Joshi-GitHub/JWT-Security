package com.project.jwtSecurity.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.jwtSecurity.entity.Client;

public interface ClientRepository extends JpaRepository<Client,Long>
{
    Optional<Client> findByUsername(String username);
}
