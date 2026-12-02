
package campus_management.dto;

// Import validation annotations
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// DTO used to receive student login details from the frontend
public class LoginRequestDTO {

    // Student email address
    // @NotBlank prevents an empty email
    // @Email checks whether the email format is valid
    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    private String email;

    // Student password
    // @NotBlank prevents an empty password
    @NotBlank(message = "Password is required")
    private String password;

    // Default constructor
    public LoginRequestDTO() {
    }

    // Returns the email address
    public String getEmail() {
        return email;
    }

    // Sets the email address
    public void setEmail(String email) {
        this.email = email;
    }

    // Returns the password
    public String getPassword() {
        return password;
    }

    // Sets the password
    public void setPassword(String password) {
        this.password = password;
    }
}
