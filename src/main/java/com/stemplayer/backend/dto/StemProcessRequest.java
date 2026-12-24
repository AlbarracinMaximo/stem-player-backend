package com.stemplayer.backend.dto;

import jakarta.validation.constraints.*;

public record StemProcessRequest(
    @NotBlank(message = "URL is required")
    @Pattern(regexp = "^https?://.*", message = "URL must start with http:// or https://")
    String url
){}