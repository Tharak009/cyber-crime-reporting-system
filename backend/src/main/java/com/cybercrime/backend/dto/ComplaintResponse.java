package com.cybercrime.backend.dto;

import java.time.LocalDateTime;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ComplaintResponse {
    private Long id;
    private String title;
    private String description;
    private String crimeType;
    private String status;
    private LocalDateTime date;
    private Long userId;
}