package com.example.Portfolio_Manager.Repository;

import com.example.Portfolio_Manager.Entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client,Long> {

//    List<Client> findById(Long id);
}
