package ra.edu.ex3.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import ra.edu.ex3.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
}
