package kg.nurtelecom.com.subscriber.service.impl;

import kg.nurtelecom.com.subscriber.mapper.SubscriberMapper;
import kg.nurtelecom.com.subscriber.mapper.TariffMapper;
import kg.nurtelecom.com.subscriber.payload.response.SubscriberResponse;
import kg.nurtelecom.com.subscriber.payload.response.TariffResponse;
import kg.nurtelecom.com.subscriber.repository.jpa.SubscriberRepository;
import kg.nurtelecom.com.subscriber.repository.jpa.TariffRepository;
import kg.nurtelecom.com.subscriber.service.ManagerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManagerServiceImpl implements ManagerService {

    private final SubscriberRepository subscriberRepository;
    private final TariffRepository tariffRepository;
    private final SubscriberMapper subscriberMapper;
    private final TariffMapper tariffMapper;

    public ManagerServiceImpl(
            SubscriberRepository subscriberRepository,
            TariffRepository tariffRepository,
            SubscriberMapper subscriberMapper,
            TariffMapper tariffMapper
    ) {
        this.subscriberRepository = subscriberRepository;
        this.tariffRepository = tariffRepository;
        this.subscriberMapper = subscriberMapper;
        this.tariffMapper = tariffMapper;
    }

    @Override
    public List<SubscriberResponse> getAllUsers() {
        return subscriberRepository.findAll()
                .stream()
                .map(subscriberMapper::toResponse)
                .toList();
    }

    @Override
    public List<TariffResponse> getAllTariffs() {
        return tariffRepository.findAll()
                .stream()
                .map(tariffMapper::toResponse)
                .toList();
    }
}