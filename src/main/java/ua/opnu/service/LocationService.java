package ua.opnu.service;

import ua.opnu.dto.LocationCreateRequest;
import ua.opnu.dto.LocationUpdateRequest;
import ua.opnu.dto.LocationResponse;
import ua.opnu.entity.Location;
import ua.opnu.exception.ConflictOperationException;
import ua.opnu.exception.ResourceNotFoundException;
import ua.opnu.repository.LocationRepository;
import ua.opnu.repository.EquipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LocationService {

    @Autowired private LocationRepository locationRepository;
    @Autowired private EquipmentRepository equipmentRepository;

    public LocationResponse createLocation(LocationCreateRequest request) {
        Location location = new Location(request.name(), request.city(), request.address());
        return mapToResponse(locationRepository.save(location));
    }

    public List<LocationResponse> getAllLocations() {
        return locationRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public LocationResponse getLocationById(Long id) {
        return locationRepository.findById(id).map(this::mapToResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Локацію з ID " + id + " не знайдено"));
    }

    public LocationResponse updateLocation(Long id, LocationUpdateRequest request) {
        Location location = locationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Локацію з ID " + id + " не знайдено"));
        location.setName(request.name());
        location.setCity(request.city());
        location.setAddress(request.address());
        return mapToResponse(locationRepository.save(location));
    }

    public void deleteLocation(Long id) {
        if (!locationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Локацію з ID " + id + " не знайдено");
        }

        if (equipmentRepository.existsByLocationId(id)) {
            throw new ConflictOperationException("Не можна видалити локацію, бо на ній є інвентар");
        }
        locationRepository.deleteById(id);
    }

    public LocationResponse mapToResponse(Location location) {
        return new LocationResponse(location.getId(), location.getName(), location.getCity(), location.getAddress());
    }
}