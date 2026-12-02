
package campus_management.service;

import campus_management.entity.Booking;
import campus_management.entity.Student;
import campus_management.entity.Resource;
import campus_management.repository.BookingRepository;
import campus_management.repository.StudentRepository;
import campus_management.repository.ResourceRepository;
import campus_management.dto.BookingResponseDTO;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

import campus_management.exception.DuplicateBookingException;
import campus_management.exception.ResourceNotFoundException;
import campus_management.exception.StudentNotFoundException;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final StudentRepository studentRepository;
    private final ResourceRepository resourceRepository;

    // Constructor injection
    public BookingService(
            BookingRepository bookingRepository,
            StudentRepository studentRepository,
            ResourceRepository resourceRepository) {

        this.bookingRepository = bookingRepository;
        this.studentRepository = studentRepository;
        this.resourceRepository = resourceRepository;
    }

    // Create a new booking
    public BookingResponseDTO createBooking(Booking booking) {

        // Validate booking date
        if (booking.getBookingDate() == null) {
            throw new IllegalArgumentException(
                    "Booking date is required."
            );
        }

        if (booking.getBookingDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Past dates cannot be booked."
            );
        }

        // Validate purpose
        if (booking.getPurpose() == null ||
                booking.getPurpose().isBlank()) {
            throw new IllegalArgumentException(
                    "Booking purpose is required."
            );
        }

        // Validate student ID
        if (booking.getStudent() == null ||
                booking.getStudent().getId() == null) {
            throw new IllegalArgumentException(
                    "Please select a valid student."
            );
        }

        // Fetch actual student from database
        Student student = studentRepository.findById(
                booking.getStudent().getId()
        ).orElseThrow(() ->
                new StudentNotFoundException("Student not found.")
        );

        // Validate resource ID
        if (booking.getResource() == null ||
                booking.getResource().getId() == null) {
            throw new IllegalArgumentException(
                    "Please select a valid resource."
            );
        }

        // Fetch actual resource from database
        Resource resource = resourceRepository.findById(
                booking.getResource().getId()
        ).orElseThrow(() ->
                new ResourceNotFoundException("Resource not found.")
        );

        // Check resource availability
        if (resource.getAvailable() == null ||
                !resource.getAvailable()) {
            throw new IllegalArgumentException(
                    "This resource is currently unavailable."
            );
        }

        // Check duplicate booking
        boolean alreadyBooked =
                bookingRepository.existsByResource_IdAndBookingDateAndStatusIn(
                        resource.getId(),
                        booking.getBookingDate(),
                        List.of("PENDING", "APPROVED")
                );

        if (alreadyBooked) {
            throw new DuplicateBookingException(
                    "This resource is already booked for the selected date."
            );
        }

        // Set actual database entities
        booking.setStudent(student);
        booking.setResource(resource);
        booking.setStatus("PENDING");

        // Save booking
        Booking savedBooking = bookingRepository.save(booking);

        return convertToDTO(savedBooking);
    }

    // Get all bookings (Admin)
    public List<BookingResponseDTO> getAllBookings() {
        return bookingRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Get bookings belonging to a particular student
    public List<BookingResponseDTO> getBookingsByStudentId(Long studentId) {

        return bookingRepository.findByStudent_Id(studentId)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Get booking by ID
    public BookingResponseDTO getBookingById(Long id) {
        Booking booking = getBookingEntityById(id);
        return convertToDTO(booking);
    }

    // Update booking status
    public BookingResponseDTO updateBookingStatus(
            Long id, String status) {

        // Validate allowed statuses
        List<String> allowedStatuses =
                List.of("PENDING", "APPROVED", "REJECTED");

        if (status == null ||
                !allowedStatuses.contains(status.trim().toUpperCase())) {

            throw new IllegalArgumentException(
                    "Invalid booking status. Allowed statuses: PENDING, APPROVED, REJECTED."
            );
        }

        // Find booking
        Booking booking = getBookingEntityById(id);

        // Update status
        booking.setStatus(status.trim().toUpperCase());

        // Save updated booking
        Booking updatedBooking = bookingRepository.save(booking);

        return convertToDTO(updatedBooking);
    }

    // Find booking entity by ID
    private Booking getBookingEntityById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking not found with ID: " + id
                        )
                );
    }

    // Convert Booking entity into BookingResponseDTO
    private BookingResponseDTO convertToDTO(Booking booking) {
        return new BookingResponseDTO(
                booking.getId(),
                booking.getStudent().getId(),
                booking.getStudent().getFullName(),
                booking.getResource().getId(),
                booking.getResource().getResourceName(),
                booking.getBookingDate(),
                booking.getPurpose(),
                booking.getStatus()
        );
    }
}
