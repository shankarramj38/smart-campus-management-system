
package campus_management.repository;

import campus_management.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    boolean existsByResource_IdAndBookingDateAndStatusIn(
            Long resourceId,
            LocalDate bookingDate,
            List<String> statuses
    );

    // Get bookings belonging to a particular student
    List<Booking> findByStudent_Id(Long studentId);
}
