package com.stemplayer.backend.controller;

import com.stemplayer.backend.dto.StemProcessRequest;
import com.stemplayer.backend.dto.StemProcessResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/stems")
public class StemController {

    @GetMapping("/health")
    public String health() {
        return "Server is running";
    }

    @PostMapping("/process")
    public ResponseEntity<StemProcessResponse> processLink(@Valid @RequestBody StemProcessRequest request) {
        System.out.println("Receive URL from cellphone: " + request.url());

        return ResponseEntity.accepted().body(new StemProcessResponse ("ACCEPTED", "PROCESSING TRACK", request.url()));
    }
}
