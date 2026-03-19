package kg.nurtelecom.com.subscriber.service.impl;

import kg.nurtelecom.com.subscriber.entity.Subscriber;
import kg.nurtelecom.com.subscriber.entity.Tariff;
import kg.nurtelecom.com.subscriber.exception.DuplicateEntityException;
import kg.nurtelecom.com.subscriber.exception.EntityNotFoundException;
import kg.nurtelecom.com.subscriber.mapper.SubscriberMapper;
import kg.nurtelecom.com.subscriber.mapper.TariffMapper;
import kg.nurtelecom.com.subscriber.payload.request.CreateTariffRequest;
import kg.nurtelecom.com.subscriber.payload.request.UpdateTariffRequest;
import kg.nurtelecom.com.subscriber.payload.response.SubscriberResponse;
import kg.nurtelecom.com.subscriber.payload.response.TariffResponse;
import kg.nurtelecom.com.subscriber.repository.jpa.SubscriberRepository;
import kg.nurtelecom.com.subscriber.repository.jpa.TariffRepository;
import kg.nurtelecom.com.subscriber.service.AdminService;
import kg.nurtelecom.com.subscriber.service.base.AbstractBaseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminServiceImpl extends AbstractBaseService implements AdminService {

    private final SubscriberRepository subscriberRepository;
    private final TariffRepository tariffRepository;
    private final SubscriberMapper subscriberMapper;
    private final TariffMapper tariffMapper;

    public AdminServiceImpl(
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

    @Override
    @Transactional
    public TariffResponse createTariff(CreateTariffRequest request) {
        if (tariffRepository.existsByName(request.name())) {
            throw new DuplicateEntityException("Tariff with this name already exists");
        }

        Tariff tariff = Tariff.builder()
                .name(request.name())
                .monthlyFee(request.monthlyFee())
                .internetGb(request.internetGb())
                .minutes(request.minutes())
                .smsCount(request.smsCount())
                .build();

        return tariffMapper.toResponse(tariffRepository.save(tariff));
    }

    @Override
    @Transactional
    public TariffResponse updateTariff(Long id, UpdateTariffRequest request) {
        validateId(id);

        Tariff tariff = tariffRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tariff not found"));

        if (!tariff.getName().equals(request.name()) && tariffRepository.existsByName(request.name())) {
            throw new DuplicateEntityException("Tariff with this name already exists");
        }

        tariff.setName(request.name());
        tariff.setMonthlyFee(request.monthlyFee());
        tariff.setInternetGb(request.internetGb());
        tariff.setMinutes(request.minutes());
        tariff.setSmsCount(request.smsCount());

        return tariffMapper.toResponse(tariffRepository.save(tariff));
    }
}