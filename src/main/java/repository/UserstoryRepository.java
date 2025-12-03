package repository;

import entity.UserStory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserstoryRepository extends JpaRepository<UserStory,Long> {
    UserStory findByUserId(Long userId);
}
