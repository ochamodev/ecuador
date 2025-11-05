package com.ochamo.identityService.api.client.service;

import com.ochamo.identityService.api.client.dto.ClientCreateReq;
import com.ochamo.identityService.api.client.dto.ClientRes;
import com.ochamo.identityService.api.client.dto.PersonUpsertReq;
import com.ochamo.identityService.api.client.repository.ClientRepository;
import com.ochamo.identityService.api.client.repository.PersonRepository;
import com.ochamo.identityService.data.entity.Client;
import com.ochamo.identityService.data.entity.Person;
import com.ochamo.identityService.data.types.ClientStatus;
import com.ochamo.identityService.exception.ConflictException;
import com.ochamo.identityService.publisher.ClientPublisher;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class ClientService {
    private final ClientRepository clients;
    private final PersonRepository persons;
    private final ClientPublisher publisher;

    @Transactional
    public ClientRes create(ClientCreateReq req) {
        if (clients.findByClientId(req.clientId()).isPresent()) {
            throw new ConflictException("Client with id " + req.clientId() + " already exists");
        }
        Person person = persons.findByIdentification(req.person().identification())
                .map(p -> mergePerson(p, req.person()))
                .orElseGet(() -> createPerson(req.person()));

        Client c = new Client();
        c.setClientId(req.clientId());
        c.setPasswordHash(hash(req.password()));
        c.setStatus(req.status()!=null ? req.status() : ClientStatus.ACTIVE);
        c.setPerson(person);

        Client saved = clients.save(c);
        ClientRes dto = toRes(saved);
        publisher.publishCreated(dto);
        return dto;
    }

    private String hash(String raw){
        if (raw==null) return "";
        return DigestUtils.md5DigestAsHex(raw.getBytes(StandardCharsets.UTF_8));
    }
    private ClientRes toRes(Client c){
        return new ClientRes(c.getId(), c.getClientId(), c.getStatus(), c.getPerson().getId());
    }
    private Person createPerson(PersonUpsertReq r){
        Person p = new Person();
        p.setName(r.name());
        p.setGender(r.gender());
        p.setBirthDate(r.birthDate());
        p.setIdentification(r.identification());
        p.setAddress(r.address());
        p.setPhoneNumber(r.phoneNumber());
        return persons.save(p);
    }

    private Person mergePerson(Person p, PersonUpsertReq r){
        if (r.name()!=null && !r.name().isBlank()) p.setName(r.name());
        if (r.gender()!=null) p.setGender(r.gender());
        if (r.birthDate()!=null) p.setBirthDate(r.birthDate());
        if (r.address()!=null) p.setAddress(r.address());
        if (r.phoneNumber()!=null) p.setPhoneNumber(r.phoneNumber());
        return persons.save(p);
    }

}
