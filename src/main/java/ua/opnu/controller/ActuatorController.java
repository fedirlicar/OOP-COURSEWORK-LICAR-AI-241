package ua.opnu.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/actuator")
public class ActuatorController {
    @GetMapping("/health")
    public ResponseEntity<String> getHealth() { return ResponseEntity.ok("Service is UP"); }

    @GetMapping("/metrics")
    public ResponseEntity<String> getMetrics() { return ResponseEntity.ok("GET /actuator/metrics OK"); }

    @GetMapping("/prometheus")
    public ResponseEntity<String> getPrometheusMetrics() { return ResponseEntity.ok("GET /actuator/prometheus OK"); }
}
