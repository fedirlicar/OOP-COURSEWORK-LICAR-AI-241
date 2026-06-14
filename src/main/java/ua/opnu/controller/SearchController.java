package ua.opnu.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/search")
public class SearchController {
    @GetMapping("/equipment")
    public ResponseEntity<String> searchEquipment(@RequestParam(required = false) String query) {
        return ResponseEntity.ok("GET /search/equipment?query=" + query + " OK");
    }
    @GetMapping("/customers")
    public ResponseEntity<String> searchCustomers(@RequestParam(required = false) String query) {
        return ResponseEntity.ok("GET /search/customers?query=" + query + " OK");
    }
    @GetMapping("/rentals")
    public ResponseEntity<String> searchRentals(@RequestParam(required = false) String query) {
        return ResponseEntity.ok("GET /search/rentals?query=" + query + " OK");
    }
}