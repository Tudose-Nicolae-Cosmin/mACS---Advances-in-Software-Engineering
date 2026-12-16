package com.instakill.api.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
public class HealthController {

    private static final Logger log = LoggerFactory.getLogger(HealthController.class);

    // Numele instantei vine din variabila de mediu INSTANCE_NAME (setata in nginx-compose.yml)
    private final String instanceName;

    public HealthController(@Value("${INSTANCE_NAME:local}") String instanceName) {
        this.instanceName = instanceName;
    }

    @GetMapping
    public Map<String, Object> health() {
        // Scriem numele instantei in log la fiecare cerere, ca sa vedem cine a raspuns
        log.info("Health request handled by {}", instanceName);

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", "UP");
        body.put("hostname", instanceName);
        return body;
    }
}
