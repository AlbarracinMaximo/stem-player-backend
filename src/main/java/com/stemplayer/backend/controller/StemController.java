package com.stemplayer.backend.controller;

import com.stemplayer.backend.model.StemRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stem")
public class StemController {
    @GetMapping("/ping")
    public String ping() {
        return "El servidor está funcionando";

    }

    @PostMapping("/procesar")
    public String procesarLink(@RequestBody StemRequest request) {
        System.out.println("Recibiendo link desde el celular: " + request.getUrl());

        return "El servidor está procesando el link: " + request.getUrl();
    }
}
