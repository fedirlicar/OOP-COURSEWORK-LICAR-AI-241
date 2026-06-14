package ua.opnu.dto;

import ua.opnu.entity.Rental.RentalStatus;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record RentalUpdateRequest(
        @NotNull LocalDate startDate,
        LocalDate endDate,
        @NotNull RentalStatus status
) {}