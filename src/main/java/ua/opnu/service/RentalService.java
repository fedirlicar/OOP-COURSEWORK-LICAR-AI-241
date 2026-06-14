package ua.opnu.service;

import ua.opnu.dto.RentalCreateRequest;
import ua.opnu.dto.RentalUpdateRequest;
import ua.opnu.dto.RentalResponse;
import ua.opnu.entity.Customer;
import ua.opnu.entity.Equipment;
import ua.opnu.entity.Location;
import ua.opnu.entity.Rental;
import ua.opnu.exception.BadRequestException;
import ua.opnu.exception.ConflictOperationException;
import ua.opnu.exception.ResourceNotFoundException;
import ua.opnu.repository.CustomerRepository;
import ua.opnu.repository.EquipmentRepository;
import ua.opnu.repository.LocationRepository;
import ua.opnu.repository.RentalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RentalService {

    @Autowired private RentalRepository rentalRepository;
    @Autowired private CustomerRepository customerRepository;
    @Autowired private EquipmentRepository equipmentRepository;
    @Autowired private LocationRepository locationRepository;

    public RentalResponse createRental(RentalCreateRequest request) {
        if (request.endDate() != null && request.endDate().isBefore(request.startDate())) {
            throw new BadRequestException("Дата завершення оренди не може бути раніше дати початку");
        }

        Customer customer = customerRepository.findById(request.customerId())
                .orElseThrow(() -> new ResourceNotFoundException("Клієнта з ID " + request.customerId() + " не знайдено"));
        Equipment equipment = equipmentRepository.findById(request.equipmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Інвентар з ID " + request.equipmentId() + " не знайдено"));
        Location location = locationRepository.findById(request.locationId())
                .orElseThrow(() -> new ResourceNotFoundException("Локацію з ID " + request.locationId() + " не знайдено"));

        if (request.status() == Rental.RentalStatus.ACTIVE && rentalRepository.existsByEquipmentIdAndStatus(request.equipmentId(), Rental.RentalStatus.ACTIVE)) {
            throw new ConflictOperationException("Цей інвентар вже активний в іншій оренді!");
        }
        Rental rental = new Rental(request.startDate(), request.endDate(), request.status());
        rental.setCustomer(customer);
        rental.setEquipment(equipment);
        rental.setLocation(location);

        return mapToResponse(rentalRepository.save(rental));
    }

    public List<RentalResponse> getAllRentals() {
        return rentalRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public List<RentalResponse> getRentalsByCustomer(Long customerId) {
        return rentalRepository.findByCustomerId(customerId).stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public RentalResponse getRentalById(Long id) {
        return rentalRepository.findById(id).map(this::mapToResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Оренду з ID " + id + " не знайдено"));
    }

    public RentalResponse updateRental(Long id, RentalUpdateRequest request) {
        Rental rental = rentalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Оренду з ID " + id + " не знайдено"));

        if (request.endDate() != null && request.endDate().isBefore(request.startDate())) {
            throw new BadRequestException("Дата завершення не може бути раніше дати початку");
        }

        rental.setStartDate(request.startDate());
        rental.setEndDate(request.endDate());
        rental.setStatus(request.status());

        return mapToResponse(rentalRepository.save(rental));
    }

    public void deleteRental(Long id) {
        if (!rentalRepository.existsById(id)) {
            throw new ResourceNotFoundException("Оренду з ID " + id + " не знайдено");
        }
        rentalRepository.deleteById(id);
    }

    public RentalResponse mapToResponse(Rental rental) {
        return new RentalResponse(rental.getId(), rental.getStartDate(), rental.getEndDate(), rental.getStatus());
    }
}