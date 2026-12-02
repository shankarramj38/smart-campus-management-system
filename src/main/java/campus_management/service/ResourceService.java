
package campus_management.service;

import campus_management.entity.Resource;
import campus_management.repository.ResourceRepository;
import campus_management.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResourceService {

    private final ResourceRepository resourceRepository;

    // Constructor injection
    public ResourceService(ResourceRepository resourceRepository) {
        this.resourceRepository = resourceRepository;
    }

    // Add a new resource
    public Resource addResource(Resource resource) {

        // Validate resource name
        if (resource.getResourceName() == null ||
                resource.getResourceName().isBlank()) {
            throw new IllegalArgumentException(
                    "Resource name is required."
            );
        }

        // Validate resource type
        if (resource.getResourceType() == null ||
                resource.getResourceType().isBlank()) {
            throw new IllegalArgumentException(
                    "Resource type is required."
            );
        }

        // Validate location
        if (resource.getLocation() == null ||
                resource.getLocation().isBlank()) {
            throw new IllegalArgumentException(
                    "Resource location is required."
            );
        }

        // Validate capacity
        if (resource.getCapacity() == null ||
                resource.getCapacity() <= 0) {
            throw new IllegalArgumentException(
                    "Resource capacity must be greater than zero."
            );
        }

        // Set default availability if not provided
        if (resource.getAvailable() == null) {
            resource.setAvailable(true);
        }

        return resourceRepository.save(resource);
    }

    // Get all resources
    public List<Resource> getAllResources() {
        return resourceRepository.findAll();
    }

    // Get resource by ID
    public Resource getResourceById(Long id) {
        return resourceRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Resource not found with ID: " + id
                        )
                );
    }

    // Update resource
    public Resource updateResource(Long id, Resource updatedResource) {

        Resource resource = getResourceById(id);

        // Validate resource name
        if (updatedResource.getResourceName() != null) {
            if (updatedResource.getResourceName().isBlank()) {
                throw new IllegalArgumentException(
                        "Resource name cannot be blank."
                );
            }
            resource.setResourceName(updatedResource.getResourceName());
        }

        // Validate resource type
        if (updatedResource.getResourceType() != null) {
            if (updatedResource.getResourceType().isBlank()) {
                throw new IllegalArgumentException(
                        "Resource type cannot be blank."
                );
            }
            resource.setResourceType(updatedResource.getResourceType());
        }

        // Validate location
        if (updatedResource.getLocation() != null) {
            if (updatedResource.getLocation().isBlank()) {
                throw new IllegalArgumentException(
                        "Resource location cannot be blank."
                );
            }
            resource.setLocation(updatedResource.getLocation());
        }

        // Validate capacity
        if (updatedResource.getCapacity() != null) {
            if (updatedResource.getCapacity() <= 0) {
                throw new IllegalArgumentException(
                        "Resource capacity must be greater than zero."
                );
            }
            resource.setCapacity(updatedResource.getCapacity());
        }

        // Update availability
        if (updatedResource.getAvailable() != null) {
            resource.setAvailable(updatedResource.getAvailable());
        }

        return resourceRepository.save(resource);
    }

    // Delete resource by ID
    public void deleteResource(Long id) {

        Resource resource = getResourceById(id);

        resourceRepository.delete(resource);
    }
}
