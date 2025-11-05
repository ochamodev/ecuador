package com.ochamo.identityService.api.client.dto;

import com.ochamo.identityService.data.types.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;

import java.time.LocalDate;

public record PersonUpsertReq (
        @NotBlank String name,
        Gender gender,
        @Past LocalDate birthDate,
        @NotBlank String identification,
        String address,
        String phoneNumber
){
}
