package com.ochamo.identityService.api.client.dto;

import com.ochamo.identityService.data.types.ClientStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ClientCreateReq(
        @NotBlank String clientId,
        @NotBlank String password,
        ClientStatus status,
        @NotNull @Valid PersonUpsertReq person
){
}
