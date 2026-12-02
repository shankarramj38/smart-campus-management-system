
package campus_management.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "resources")
public class Resource {

    // Unique ID for each resource
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Name of the resource
    @Column(nullable = false)
    private String resourceName;

    // Type: Lab, Classroom, Seminar Hall, etc.
    @Column(nullable = false)
    private String resourceType;

    // Location of the resource
    private String location;

    // Maximum number of people
    private Integer capacity;

    // Resource availability (default is true)
    private Boolean available = true;

    // Default constructor required by JPA
    public Resource() {
    }

    // Getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getResourceName() {
        return resourceName;
    }

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    public String getResourceType() {
        return resourceType;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }
}
