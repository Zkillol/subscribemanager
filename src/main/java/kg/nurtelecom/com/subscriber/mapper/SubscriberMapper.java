package kg.nurtelecom.com.subscriber.mapper;

import kg.nurtelecom.com.subscriber.entity.Subscriber;
import kg.nurtelecom.com.subscriber.payload.response.SubscriberResponse;
import org.springframework.stereotype.Component;

@Component
public class SubscriberMapper {

    private final TariffMapper tariffMapper;

    public SubscriberMapper(TariffMapper tariffMapper) {
        this.tariffMapper = tariffMapper;
    }

    public SubscriberResponse toResponse(Subscriber subscriber) {
        return new SubscriberResponse(
                subscriber.getId(),
                subscriber.getFullName(),
                subscriber.getUsername(),
                subscriber.getPhoneNumber(),
                subscriber.getEmail(),
                subscriber.getBalance(),
                subscriber.getStatus() != null ? subscriber.getStatus().name() : null,
                subscriber.getPhotoPath(),
                tariffMapper.toResponse(subscriber.getTariff()),
                subscriber.getCreatedAt()
        );
    }
}