package com.ochamo.identityService.api.client.controller;

import com.ochamo.identityService.api.client.dto.ClientCreateReq;
import com.ochamo.identityService.api.client.dto.ClientRes;
import com.ochamo.identityService.api.client.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {
    private final ClientService clientService;

    @PostMapping
    public ResponseEntity<ClientRes> create(@Valid @RequestBody ClientCreateReq request) {
        return ResponseEntity.ok(clientService.create(request));
    }

}
