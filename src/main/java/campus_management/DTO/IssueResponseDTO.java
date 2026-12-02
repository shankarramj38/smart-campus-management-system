
package campus_management.dto;

import java.time.LocalDate;

public class IssueResponseDTO {

    private Long issueId;
    private Long studentId;
    private String studentName;
    private String title;
    private String description;
    private LocalDate reportedDate;
    private String status;

    // Constructor
    public IssueResponseDTO(Long issueId, Long studentId, String studentName,
                            String title, String description,
                            LocalDate reportedDate, String status) {
        this.issueId = issueId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.title = title;
        this.description = description;
        this.reportedDate = reportedDate;
        this.status = status;
    }

    // Getters
    public Long getIssueId() {
        return issueId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getReportedDate() {
        return reportedDate;
    }

    public String getStatus() {
        return status;
    }
}
