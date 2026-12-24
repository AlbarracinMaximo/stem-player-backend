package com.stemplayer.backend.dto;

public record StemProcessResponse(
    String status,
    String message,
    String url
){}