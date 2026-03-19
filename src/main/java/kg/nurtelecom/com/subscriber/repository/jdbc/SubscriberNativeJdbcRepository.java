package kg.nurtelecom.com.subscriber.repository.jdbc;

import kg.nurtelecom.com.subscriber.entity.Subscriber;
import kg.nurtelecom.com.subscriber.entity.SubscriberStatus;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Optional;

@Repository
public class SubscriberNativeJdbcRepository {

    private final DataSource dataSource;

    public SubscriberNativeJdbcRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public Optional<Subscriber> findByEmail(String email) {
        String sql = """
                select id, full_name, phone_number, email, pin, balance, status, photo_path, created_at
                from subscribers
                where email = ?
                """;

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, email);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    Subscriber subscriber = new Subscriber();
                    subscriber.setId(rs.getLong("id"));
                    subscriber.setFullName(rs.getString("full_name"));
                    subscriber.setPhoneNumber(rs.getString("phone_number"));
                    subscriber.setEmail(rs.getString("email"));
                    subscriber.setPin(rs.getString("pin"));
                    subscriber.setBalance(rs.getBigDecimal("balance"));
                    subscriber.setPhotoPath(rs.getString("photo_path"));
                    subscriber.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                    subscriber.setStatus(SubscriberStatus.valueOf(rs.getString("status")));
                    return Optional.of(subscriber);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to execute native JDBC query", e);
        }

        return Optional.empty();
    }
}