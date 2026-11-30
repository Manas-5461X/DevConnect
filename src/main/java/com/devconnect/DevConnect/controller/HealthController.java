package com.devconnect.DevConnect.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.* ;

@RestController
public class HealthController {

    @GetMapping("/health")
    public String health(){
        return "Devconnet Backend is live";
    }

    @GetMapping("/api/v1/status")
    public Map<String,Object> status(){
        Map<String,Object> map = new HashMap<>();
        map.put("service","Devconnect");
        map.put("status","Running");
        map.put("version","1.0");
        map.put("Timestamp", LocalDateTime.now().toString());
        return map;
    }
}
