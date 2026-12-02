
package campus_management.repository;

// Import Student entity
import campus_management.entity.Student;

// Import Spring Data JPA
import org.springframework.data.jpa.repository.JpaRepository;

// Import Optional to handle cases where a student is not found
import java.util.Optional;

// Repository interface for Student database operations
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Checks whether an email already exists in the database
    // Used during student registration to prevent duplicate emails
    boolean existsByEmail(String email);

    // Finds and returns a student using their email address
    // Used during student login to retrieve student details
    // Optional means the student may or may not exist


    Optional<Student> findByEmail(String email);

}
