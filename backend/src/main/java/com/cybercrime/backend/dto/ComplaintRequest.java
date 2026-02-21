package com.cybercrime.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ComplaintRequest {

    @NotBlank
    private String title;

    @NotBlank
    private String description;

    @NotBlank
    private String crimeType;

    @NotNull
    private Long userId;
}