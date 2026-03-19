package kg.nurtelecom.com.subscriber.repository.jdbc;

import kg.nurtelecom.com.subscriber.entity.Subscriber;
import kg.nurtelecom.com.subscriber.repository.mapper.SubscriberRowMapper;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class SubscriberJdbcClientRepository {

    private final JdbcClient jdbcClient;

    public SubscriberJdbcClientRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public Optional<Subscriber> findByPhoneNumber(String phoneNumber) {
        String sql = """
                select id, full_name, phone_number, email, pin, balance, status, photo_path, created_at
                from subscribers
                where phone_number = :phoneNumber
                """;

        return jdbcClient.sql(sql)
                .param("phoneNumber", phoneNumber)
                .query(new SubscriberRowMapper())
                .optional();
    }
}