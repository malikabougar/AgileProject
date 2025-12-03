package repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductBacklog extends JpaRepository<ProductBacklog, Long> {
    
}
