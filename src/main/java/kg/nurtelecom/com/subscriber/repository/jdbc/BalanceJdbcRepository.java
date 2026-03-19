package kg.nurtelecom.com.subscriber.repository.jdbc;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public class BalanceJdbcRepository {

    private final JdbcTemplate jdbcTemplate;

    public BalanceJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int topUpBalance(Long subscriberId, BigDecimal amount) {
        String sql = """
                update subscribers
                set balance = balance + ?
                where id = ?
                """;

        return jdbcTemplate.update(sql, amount, subscriberId);
    }

    public int withdrawBalance(Long subscriberId, BigDecimal amount) {
        String sql = """
                update subscribers
                set balance = balance - ?
                where id = ? and balance >= ?
                """;

        return jdbcTemplate.update(sql, amount, subscriberId, amount);
    }
}