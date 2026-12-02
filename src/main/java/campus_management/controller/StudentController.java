
package campus_management.controller;

// Import request and response DTOs
import campus_management.dto.StudentRequestDTO;
import campus_management.dto.StudentResponseDTO;

// Import service layer
import campus_management.service.StudentService;

// Import Spring Web annotations
import org.springframework.web.bind.annotation.*;

// Used to validate incoming request data
import jakarta.validation.Valid;

// Used to define HTTP status codes
import org.springframework.http.HttpStatus;

// Used to customize HTTP responses
import org.springframework.http.ResponseEntity;

import campus_management.dto.LoginRequestDTO;
import campus_management.dto.LoginResponseDTO;
import org.springframework.web.bind.annotation.CrossOrigin;
@CrossOrigin(origins = "*")
@RestController
// Tells Spring Boot that this class handles REST API requests
// All APIs in this class will start with /api/students
@RequestMapping("/api/students")
public class StudentController {

    // Creates a reference to StudentService
    // Controller uses the service to perform business operations
    private final StudentService studentService;

    // Constructor injection
    // Spring Boot automatically provides the StudentService object
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // STUDENT REGISTRATION API
    // HTTP Method: POST
    // URL: http://localhost:8080/api/students/register

    @PostMapping("/register")
    public ResponseEntity<StudentResponseDTO> registerStudent(

            // @RequestBody converts incoming JSON into StudentRequestDTO
            // @Valid checks the validation rules defined in the DTO
            @Valid @RequestBody StudentRequestDTO request) {

        // Send registration data to StudentService
        // Service handles duplicate checking, password hashing and saving
        StudentResponseDTO response =
                studentService.registerStudent(request);

        // Return HTTP 201 CREATED with the student response
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }
    // Handles student login requests
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> loginStudent(
            @Valid @RequestBody LoginRequestDTO request) {

        // Call the service to verify the student's login details
        LoginResponseDTO response = studentService.loginStudent(request);

        // Return HTTP 200 (OK) after successful login
        return ResponseEntity.ok(response);
    }
    // GET ALL STUDENTS API
// URL: http://localhost:8080/api/students
    @GetMapping
    public ResponseEntity<?> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }
}
