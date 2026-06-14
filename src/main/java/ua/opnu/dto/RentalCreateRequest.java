package ua.opnu.dto;

import ua.opnu.entity.Rental.RentalStatus;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record RentalCreateRequest(
        @NotNull LocalDate startDate,
        LocalDate endDate,
        @NotNull RentalStatus status,
        @NotNull Long customerId,
        @NotNull Long equipmentId,
        @NotNull Long locationId
) {}