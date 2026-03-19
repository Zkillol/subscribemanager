package kg.nurtelecom.com.subscriber.service;

import kg.nurtelecom.com.subscriber.payload.response.BalanceResponse;

import java.math.BigDecimal;

public interface BalanceService {

    BalanceResponse topUp(Long subscriberId, BigDecimal amount);
}
