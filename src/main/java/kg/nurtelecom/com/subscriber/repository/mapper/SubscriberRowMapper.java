package kg.nurtelecom.com.subscriber.repository.mapper;

import kg.nurtelecom.com.subscriber.entity.Subscriber;
import kg.nurtelecom.com.subscriber.entity.SubscriberStatus;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class SubscriberRowMapper implements RowMapper<Subscriber> {

    @Override
    public Subscriber mapRow(ResultSet rs, int rowNum) throws SQLException {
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
        return subscriber;
    }
}