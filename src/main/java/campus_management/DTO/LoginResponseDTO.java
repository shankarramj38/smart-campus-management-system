
package campus_management.dto;

// DTO used to send login results back to the frontend
public class LoginResponseDTO {

    // Student's database ID
    private Long id;

    // Student's name
    private String fullName;

    // Student's email
    private String email;

    // Message describing the login result
    private String message;

    // Default constructor
    public LoginResponseDTO() {
    }

    // Constructor to initialize login response details
    public LoginResponseDTO(
            Long id,
            String fullName,
            String email,
            String message) {

        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.message = message;
    }

    // Returns student ID
    public Long getId() {
        return id;
    }

    // Returns student name
    public String getFullName() {
        return fullName;
    }

    // Returns student email
    public String getEmail() {
        return email;
    }

    // Returns login message
    public String getMessage() {
        return message;
    }
}
