package ua.opnu.repository;

import ua.opnu.entity.Rental;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RentalRepository extends JpaRepository<Rental, Long> {
    List<Rental> findByCustomerId(Long customerId);
    boolean existsByEquipmentIdAndStatus(Long equipmentId, Rental.RentalStatus status);
    boolean existsByCustomerIdAndStatus(Long customerId, Rental.RentalStatus status);
}