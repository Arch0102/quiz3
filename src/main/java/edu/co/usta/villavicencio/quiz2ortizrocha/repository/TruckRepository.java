package edu.co.usta.villavicencio.quiz2ortizrocha.repository;

import edu.co.usta.villavicencio.quiz2ortizrocha.entity.Truck;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TruckRepository extends JpaRepository<Truck, Long> {
    boolean existsByPlate(String plate);
    boolean existsByDriverId(Long driverId);
    Optional<Truck> findByDriverUsername(String username);
}
