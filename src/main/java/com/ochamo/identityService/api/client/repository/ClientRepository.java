package com.ochamo.identityService.api.client.repository;

import com.ochamo.identityService.data.entity.Client;
import com.ochamo.identityService.data.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ClientRepository extends JpaRepository<Client, UUID> {
    Optional<Client> findByClientId(String clientId);
}
