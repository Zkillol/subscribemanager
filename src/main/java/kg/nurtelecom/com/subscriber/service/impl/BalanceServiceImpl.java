package kg.nurtelecom.com.subscriber.service.impl;

import kg.nurtelecom.com.subscriber.payload.response.BalanceResponse;
import kg.nurtelecom.com.subscriber.entity.Subscriber;
import kg.nurtelecom.com.subscriber.exception.EntityNotFoundException;
import kg.nurtelecom.com.subscriber.repository.jdbc.BalanceJdbcRepository;
import kg.nurtelecom.com.subscriber.repository.jpa.SubscriberRepository;
import kg.nurtelecom.com.subscriber.service.BalanceService;
import kg.nurtelecom.com.subscriber.service.base.AbstractBaseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class BalanceServiceImpl extends AbstractBaseService implements BalanceService {

    private final BalanceJdbcRepository balanceJdbcRepository;
    private final SubscriberRepository subscriberRepository;

    public BalanceServiceImpl(
            BalanceJdbcRepository balanceJdbcRepository,
            SubscriberRepository subscriberRepository
    ) {
        this.balanceJdbcRepository = balanceJdbcRepository;
        this.subscriberRepository = subscriberRepository;
    }

    @Override
    @Transactional
    public BalanceResponse topUp(Long subscriberId, BigDecimal amount) {
        validateId(subscriberId);

        Subscriber subscriber = subscriberRepository.findById(subscriberId)
                .orElseThrow(() -> new EntityNotFoundException("Subscriber not found"));

        int updated = balanceJdbcRepository.topUpBalance(subscriberId, amount);
        checkUpdatedRows(updated, "Failed to update subscriber balance");

        Subscriber updatedSubscriber = subscriberRepository.findById(subscriberId)
                .orElseThrow(() -> new EntityNotFoundException("Subscriber not found after balance update"));

        return new BalanceResponse(
                updatedSubscriber.getId(),
                updatedSubscriber.getBalance(),
                "Balance topped up successfully"
        );
    }
}