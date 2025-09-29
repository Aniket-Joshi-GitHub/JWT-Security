package com.project.jwtSecurity.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.project.jwtSecurity.entity.Data;

public interface DataRepository extends JpaRepository<Data, Long>
{
    
}
