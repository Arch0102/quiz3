package edu.co.usta.villavicencio.quiz2ortizrocha.repository;

import edu.co.usta.villavicencio.quiz2ortizrocha.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByUsername(String username);
    boolean existsByUsername(String username);
}