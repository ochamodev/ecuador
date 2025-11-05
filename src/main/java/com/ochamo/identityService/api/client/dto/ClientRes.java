package com.ochamo.identityService.api.client.dto;

import com.ochamo.identityService.data.types.ClientStatus;

import java.util.UUID;

public record ClientRes(
        UUID id,
        String clientId,
        ClientStatus status,
        UUID personId
){ }
