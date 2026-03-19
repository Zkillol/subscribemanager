package kg.nurtelecom.com.subscriber.repository.jpa;

import kg.nurtelecom.com.subscriber.entity.Tariff;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TariffRepository extends JpaRepository<Tariff, Long> {

    Optional<Tariff> findByName(String name);

    List<Tariff> findAll();

    boolean existsByName(String name);
}