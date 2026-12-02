
package campus_management.controller;

import campus_management.dto.BookingResponseDTO;
import campus_management.entity.Booking;
import campus_management.service.BookingService;
import campus_management.repository.StudentRepository;
import campus_management.entity.Student;
import campus_management.exception.StudentNotFoundException;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final StudentRepository studentRepository;

    public BookingController(
            BookingService bookingService,
            StudentRepository studentRepository) {

        this.bookingService = bookingService;
        this.studentRepository = studentRepository;
    }

    // Create booking
    @PostMapping
    public BookingResponseDTO createBooking(
            @RequestBody Booking booking,
            Authentication authentication) {

        // Identify logged-in student using authenticated email
        Student student = studentRepository.findByEmail(
                authentication.getName()
        ).orElseThrow(() ->
                new StudentNotFoundException("Student not found.")
        );

        // Ignore student ID sent by frontend
        booking.setStudent(student);

        return bookingService.createBooking(booking);
    }

    // Get all bookings (Admin only)
    @GetMapping
    public List<BookingResponseDTO> getAllBookings() {
        return bookingService.getAllBookings();
    }

    // Get logged-in student's bookings
    @GetMapping("/my-bookings")
    public List<BookingResponseDTO> getMyBookings(
            Authentication authentication) {

        Student student = studentRepository.findByEmail(
                authentication.getName()
        ).orElseThrow(() ->
                new StudentNotFoundException("Student not found.")
        );

        return bookingService.getBookingsByStudentId(student.getId());
    }

    // Get booking by ID (Admin)
    @GetMapping("/{id}")
    public BookingResponseDTO getBookingById(@PathVariable Long id) {
        return bookingService.getBookingById(id);
    }

    // Update booking status (Admin)
    @PutMapping("/{id}/status")
    public BookingResponseDTO updateBookingStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return bookingService.updateBookingStatus(id, status);
    }
}
