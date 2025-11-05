package com.ochamo.identityService.api.client.repository;

import com.ochamo.identityService.data.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PersonRepository extends JpaRepository<Person, UUID> {
    Optional<Person> findByIdentification(String identification);
}
