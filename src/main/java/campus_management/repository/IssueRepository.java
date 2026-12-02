
package campus_management.repository;

import campus_management.entity.Issue;
import org.springframework.data.jpa.repository.JpaRepository;
import campus_management.entity.Issue;
import java.util.List;
// Provides database operations for Issue
public interface IssueRepository extends JpaRepository<Issue, Long> {
    List<Issue> findByStudent_Id(Long studentId);
}
