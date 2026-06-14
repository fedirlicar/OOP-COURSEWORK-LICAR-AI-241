package ua.opnu.dto;

public record EquipmentResponse(
        Long id,
        String name,
        String description,
        String condition,
        Boolean available
) {}