package repository;

import entity.ProductBacklog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductBacklogRepository extends JpaRepository<ProductBacklog,Long> {
    ProductBacklog findByEpicId(Long epicId);
}
