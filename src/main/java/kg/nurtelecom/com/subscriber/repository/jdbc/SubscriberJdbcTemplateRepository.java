package kg.nurtelecom.com.subscriber.repository.jdbc;

import kg.nurtelecom.com.subscriber.entity.Subscriber;
import kg.nurtelecom.com.subscriber.repository.mapper.SubscriberRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class SubscriberJdbcTemplateRepository {

    private final JdbcTemplate jdbcTemplate;

    public SubscriberJdbcTemplateRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Subscriber> findAll() {
        String sql = """
                select id, full_name, phone_number, email, pin, balance, status, photo_path, created_at
                from subscribers
                order by id
                """;

        return jdbcTemplate.query(sql, new SubscriberRowMapper());
    }

    public Optional<Subscriber> findById(Long id) {
        String sql = """
                select id, full_name, phone_number, email, pin, balance, status, photo_path, created_at
                from subscribers
                where id = ?
                """;

        List<Subscriber> result = jdbcTemplate.query(sql, new SubscriberRowMapper(), id);
        return result.stream().findFirst();
    }
}