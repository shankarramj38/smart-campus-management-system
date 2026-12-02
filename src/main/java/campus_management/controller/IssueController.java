
package campus_management.controller;

import campus_management.dto.IssueResponseDTO;
import campus_management.entity.Issue;
import campus_management.entity.Student;
import campus_management.repository.StudentRepository;
import campus_management.service.IssueService;
import campus_management.exception.StudentNotFoundException;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private final IssueService issueService;
    private final StudentRepository studentRepository;

    // Constructor injection
    public IssueController(
            IssueService issueService,
            StudentRepository studentRepository) {

        this.issueService = issueService;
        this.studentRepository = studentRepository;
    }

    // Create a new issue
    @PostMapping
    public IssueResponseDTO createIssue(
            @RequestBody Issue issue,
            Authentication authentication) {

        Student student = studentRepository.findByEmail(
                authentication.getName()
        ).orElseThrow(() ->
                new StudentNotFoundException("Student not found.")
        );

        issue.setStudent(student);

        return issueService.createIssue(issue);
    }

    // Get all reported issues (Admin)
    @GetMapping
    public List<IssueResponseDTO> getAllIssues() {
        return issueService.getAllIssues();
    }

    // Get logged-in student's issues
    @GetMapping("/my-issues")
    public List<IssueResponseDTO> getMyIssues(
            Authentication authentication) {

        Student student = studentRepository.findByEmail(
                authentication.getName()
        ).orElseThrow(() ->
                new StudentNotFoundException("Student not found.")
        );

        return issueService.getIssuesByStudentId(student.getId());
    }

    // Get issue by ID (Admin)
    @GetMapping("/{id}")
    public IssueResponseDTO getIssueById(@PathVariable Long id) {
        return issueService.getIssueById(id);
    }

    // Update issue status (Admin)
    @PutMapping("/{id}/status")
    public IssueResponseDTO updateIssueStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return issueService.updateIssueStatus(id, status);
    }
}
