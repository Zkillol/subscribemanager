package kg.nurtelecom.com.subscriber.repository.jpa;

import kg.nurtelecom.com.subscriber.entity.Subscriber;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SubscriberRepository extends JpaRepository<Subscriber, Long> {

    Optional<Subscriber> findByPhoneNumber(String phoneNumber);

    Optional<Subscriber> findByEmail(String email);

    Optional<Subscriber> findByUsername(String username);

    boolean existsByPhoneNumber(String phoneNumber);

    boolean existsByEmail(String email);
}