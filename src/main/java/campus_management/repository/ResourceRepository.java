
package campus_management.repository;

import campus_management.entity.Resource;
import org.springframework.data.jpa.repository.JpaRepository;

// Repository connects our Resource entity with the database
public interface ResourceRepository extends JpaRepository<Resource, Long> {

}
