
package campus_management.service;

import campus_management.dto.StudentRequestDTO;
import campus_management.dto.StudentResponseDTO;
import campus_management.entity.Student;
import campus_management.repository.StudentRepository;
import campus_management.exception.EmailAlreadyExistsException;
import campus_management.exception.InvalidCredentialsException;
import campus_management.dto.LoginRequestDTO;
import campus_management.dto.LoginResponseDTO;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.regex.Pattern;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public StudentService(
            StudentRepository studentRepository,
            PasswordEncoder passwordEncoder) {

        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Register a new student
    public StudentResponseDTO registerStudent(StudentRequestDTO request) {

        // Check request
        if (request == null) {
            throw new IllegalArgumentException(
                    "Student details are required."
            );
        }

        // Validate student name
        if (request.getFullName() == null ||
                request.getFullName().isBlank()) {
            throw new IllegalArgumentException(
                    "Student name is required."
            );
        }

        // Validate email
        if (request.getEmail() == null ||
                request.getEmail().isBlank()) {
            throw new IllegalArgumentException(
                    "Email is required."
            );
        }

        String email = request.getEmail().trim().toLowerCase();

        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException(
                    "Please enter a valid email address."
            );
        }

        // Validate password
        if (request.getPassword() == null ||
                request.getPassword().length() < 8) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters."
            );
        }

        // Validate department
        if (request.getDepartment() == null ||
                request.getDepartment().isBlank()) {
            throw new IllegalArgumentException(
                    "Department is required."
            );
        }

        // Validate study year
        if (request.getStudyYear() == null ||
                request.getStudyYear() <= 0) {
            throw new IllegalArgumentException(
                    "Study year must be greater than zero."
            );
        }

        // Check duplicate email
        if (studentRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException(
                    "Email already registered!"
            );
        }

        // Create student
        Student student = new Student();

        student.setFullName(request.getFullName().trim());
        student.setEmail(email);

        // Encrypt password using BCrypt
        student.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        student.setDepartment(request.getDepartment().trim());
        student.setStudyYear(request.getStudyYear());

        // Save student
        Student savedStudent = studentRepository.save(student);

        return new StudentResponseDTO(
                savedStudent.getId(),
                savedStudent.getFullName(),
                savedStudent.getEmail(),
                savedStudent.getDepartment(),
                savedStudent.getStudyYear()
        );
    }

    // Student login
    public LoginResponseDTO loginStudent(LoginRequestDTO request) {

        if (request == null ||
                request.getEmail() == null ||
                request.getEmail().isBlank() ||
                request.getPassword() == null ||
                request.getPassword().isBlank()) {

            throw new InvalidCredentialsException(
                    "Invalid email or password!"
            );
        }

        String email = request.getEmail().trim().toLowerCase();

        // Find student by email
        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() ->
                        new InvalidCredentialsException(
                                "Invalid email or password!"
                        )
                );

        // Verify BCrypt password
        if (!passwordEncoder.matches(
                request.getPassword(),
                student.getPassword())) {

            throw new InvalidCredentialsException(
                    "Invalid email or password!"
            );
        }

        // Return safe student details
        return new LoginResponseDTO(
                student.getId(),
                student.getFullName(),
                student.getEmail(),
                "Login successful!"
        );
    }

    // Get all registered students
    public List<StudentResponseDTO> getAllStudents() {

        return studentRepository.findAll()
                .stream()
                .map(student -> new StudentResponseDTO(
                        student.getId(),
                        student.getFullName(),
                        student.getEmail(),
                        student.getDepartment(),
                        student.getStudyYear()
                ))
                .toList();
    }
}
