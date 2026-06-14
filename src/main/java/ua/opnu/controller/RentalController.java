package ua.opnu.controller;

import ua.opnu.dto.RentalCreateRequest;
import ua.opnu.dto.RentalUpdateRequest;
import ua.opnu.dto.RentalResponse;
import ua.opnu.service.RentalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rentals")
public class RentalController {

    @Autowired private RentalService rentalService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RentalResponse createRental(@Valid @RequestBody RentalCreateRequest request) {
        return rentalService.createRental(request);
    }

    @GetMapping
    public List<RentalResponse> getAllRentals() {
        return rentalService.getAllRentals();
    }

    @GetMapping("/{id}")
    public RentalResponse getRentalById(@PathVariable Long id) {
        return rentalService.getRentalById(id);
    }

    @PutMapping("/{id}")
    public RentalResponse updateRental(@PathVariable Long id, @Valid @RequestBody RentalUpdateRequest request) {
        return rentalService.updateRental(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRental(@PathVariable Long id) {
        rentalService.deleteRental(id);
    }
}