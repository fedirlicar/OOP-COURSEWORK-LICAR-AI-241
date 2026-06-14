package ua.opnu.dto;

import ua.opnu.entity.Rental.RentalStatus;
import java.time.LocalDate;

public record RentalResponse(
        Long id,
        LocalDate startDate,
        LocalDate endDate,
        RentalStatus status
) {}