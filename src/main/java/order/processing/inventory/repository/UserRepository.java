package order.processing.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import order.processing.inventory.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByUserIdAndPassword(String userId, String password);
}

