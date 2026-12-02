
package campus_management.service;

import campus_management.entity.Issue;
import campus_management.repository.IssueRepository;
import campus_management.dto.IssueResponseDTO;
import campus_management.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IssueService {

    private final IssueRepository issueRepository;

    // Constructor injection
    public IssueService(IssueRepository issueRepository) {
        this.issueRepository = issueRepository;
    }

    // Create a new issue
    public IssueResponseDTO createIssue(Issue issue) {

        issue.setStatus("OPEN");

        Issue savedIssue = issueRepository.save(issue);

        return convertToDTO(savedIssue);
    }

    // Get all reported issues
    public List<IssueResponseDTO> getAllIssues() {
        return issueRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Get issues reported by a specific student
    public List<IssueResponseDTO> getIssuesByStudentId(Long studentId) {
        return issueRepository.findByStudent_Id(studentId)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Get issue by ID
    public IssueResponseDTO getIssueById(Long id) {
        Issue issue = getIssueEntityById(id);

        return convertToDTO(issue);
    }

    // Update issue status
    public IssueResponseDTO updateIssueStatus(Long id, String status) {

        List<String> allowedStatuses =
                List.of("OPEN", "IN_PROGRESS", "RESOLVED");

        if (status == null ||
                !allowedStatuses.contains(status.trim().toUpperCase())) {

            throw new IllegalArgumentException(
                    "Invalid issue status. Allowed statuses: OPEN, IN_PROGRESS, RESOLVED."
            );
        }

        Issue issue = getIssueEntityById(id);

        issue.setStatus(status.trim().toUpperCase());

        Issue updatedIssue = issueRepository.save(issue);

        return convertToDTO(updatedIssue);
    }

    // Find issue entity by ID
    private Issue getIssueEntityById(Long id) {
        return issueRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Issue not found with ID: " + id
                        )
                );
    }

    // Convert Issue entity into IssueResponseDTO
    private IssueResponseDTO convertToDTO(Issue issue) {
        return new IssueResponseDTO(
                issue.getId(),
                issue.getStudent().getId(),
                issue.getStudent().getFullName(),
                issue.getTitle(),
                issue.getDescription(),
                issue.getReportedDate(),
                issue.getStatus()
        );
    }
}
