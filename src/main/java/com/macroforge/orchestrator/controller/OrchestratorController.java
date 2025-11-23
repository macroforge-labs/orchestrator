package com.macroforge.orchestrator.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.orchestrator.client.CoreapiClient;
@RestController
@RequestMapping("/v2")
public class OrchestratorController {
    private final CoreapiClient coreapiClient;
    public OrchestratorController(CoreapiClient coreapiClient) {
        this.coreapiClient = coreapiClient;
    }

    @GetMapping("/{id}")
    public String getOrchestrator(@PathVariable String id) {
        String coreapiData = coreapiClient.fetchCoreapi(id);        return "{"broken":true,"id":"" + id + ""}";
    }
}
