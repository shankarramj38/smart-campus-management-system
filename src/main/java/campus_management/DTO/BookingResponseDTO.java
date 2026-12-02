package campus_management.dto;

import java.time.LocalDate;

public class BookingResponseDTO {

    private Long bookingId;
    private Long studentId;
    private String studentName;
    private Long resourceId;
    private String resourceName;
    private LocalDate bookingDate;
    private String purpose;
    private String status;

    // Constructor
    public BookingResponseDTO(Long bookingId, Long studentId, String studentName,
                              Long resourceId, String resourceName,
                              LocalDate bookingDate, String purpose, String status) {
        this.bookingId = bookingId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.resourceId = resourceId;
        this.resourceName = resourceName;
        this.bookingDate = bookingDate;
        this.purpose = purpose;
        this.status = status;
    }

    // Getters
    public Long getBookingId() {
        return bookingId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public Long getResourceId() {
        return resourceId;
    }

    public String getResourceName() {
        return resourceName;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public String getPurpose() {
        return purpose;
    }

    public String getStatus() {
        return status;
    }
}