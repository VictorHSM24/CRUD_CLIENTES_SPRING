package com.victor_hugo.clients.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.victor_hugo.clients.entities.Client;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

}