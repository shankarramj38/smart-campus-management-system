
package campus_management.dto;

public class StudentResponseDTO {

    private Long id;
    private String fullName;
    private String email;
    private String department;
    private Integer studyYear;

    public StudentResponseDTO() {
    }

    public StudentResponseDTO(
            Long id,
            String fullName,
            String email,
            String department,
            Integer studyYear) {

        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.department = department;
        this.studyYear = studyYear;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public Integer getStudyYear() {
        return studyYear;
    }
}
