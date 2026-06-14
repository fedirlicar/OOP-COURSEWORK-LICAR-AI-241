package ua.opnu.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {
    @GetMapping("/equipment/count")
    public ResponseEntity<String> getEquipmentCount() { return ResponseEntity.ok("GET /analytics/equipment/count OK"); }

    @GetMapping("/customers/count")
    public ResponseEntity<String> getCustomersCount() { return ResponseEntity.ok("GET /analytics/customers/count OK"); }

    @GetMapping("/rentals/active")
    public ResponseEntity<String> getActiveRentalsAnalytics() { return ResponseEntity.ok("GET /analytics/rentals/active OK"); }

    @GetMapping("/equipment/by-category")
    public ResponseEntity<String> getEquipmentByCategory() { return ResponseEntity.ok("GET /analytics/equipment/by-category OK"); }

    @GetMapping("/locations/workload")
    public ResponseEntity<String> getLocationsWorkload() { return ResponseEntity.ok("GET /analytics/locations/workload OK"); }
}