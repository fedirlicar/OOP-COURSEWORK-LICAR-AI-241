package ua.opnu.service;

import ua.opnu.dto.EquipmentCreateRequest;
import ua.opnu.dto.EquipmentUpdateRequest;
import ua.opnu.dto.EquipmentResponse;
import ua.opnu.entity.Equipment;
import ua.opnu.entity.Location;
import ua.opnu.entity.Rental;
import ua.opnu.exception.ConflictOperationException;
import ua.opnu.exception.ResourceNotFoundException;
import ua.opnu.repository.EquipmentRepository;
import ua.opnu.repository.LocationRepository;
import ua.opnu.repository.RentalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EquipmentService {

    @Autowired private EquipmentRepository equipmentRepository;
    @Autowired private LocationRepository locationRepository;
    @Autowired private RentalRepository rentalRepository;

    public EquipmentResponse createEquipment(EquipmentCreateRequest request) {
        Location location = locationRepository.findById(request.locationId())
                .orElseThrow(() -> new ResourceNotFoundException("Локацію з ID " + request.locationId() + " не знайдено"));

        Equipment equipment = new Equipment(request.name(), request.description(), request.condition(), request.available());
        equipment.setLocation(location);
        return mapToResponse(equipmentRepository.save(equipment));
    }

    public List<EquipmentResponse> getAllEquipment() {
        return equipmentRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public List<EquipmentResponse> getEquipmentByLocation(Long locationId) {
        return equipmentRepository.findByLocationId(locationId).stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public EquipmentResponse getEquipmentById(Long id) {
        return equipmentRepository.findById(id).map(this::mapToResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Інвентар з ID " + id + " не знайдено"));
    }

    public EquipmentResponse updateEquipment(Long id, EquipmentUpdateRequest request) {
        Equipment equipment = equipmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Інвентар з ID " + id + " не знайдено"));

        Location location = locationRepository.findById(request.locationId())
                .orElseThrow(() -> new ResourceNotFoundException("Локацію з ID " + request.locationId() + " не знайдено"));

        equipment.setName(request.name());
        equipment.setDescription(request.description());
        equipment.setCondition(request.condition());
        equipment.setAvailable(request.available());
        equipment.setLocation(location);

        return mapToResponse(equipmentRepository.save(equipment));
    }

    public void deleteEquipment(Long id) {
        if (!equipmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Інвентар з ID " + id + " не знайдено");
        }
        if (rentalRepository.existsByEquipmentIdAndStatus(id, Rental.RentalStatus.ACTIVE)) {
            throw new ConflictOperationException("Не можна видалити інвентар, який зараз орендується");
        }
        equipmentRepository.deleteById(id);
    }

    public EquipmentResponse mapToResponse(Equipment equipment) {
        return new EquipmentResponse(equipment.getId(), equipment.getName(), equipment.getDescription(), equipment.getCondition(), equipment.getAvailable());
    }
}
