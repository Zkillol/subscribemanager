package kg.nurtelecom.com.subscriber.service.impl;

import kg.nurtelecom.com.subscriber.payload.request.SubscriberCreateRequest;
import kg.nurtelecom.com.subscriber.payload.request.SubscriberUpdateRequest;
import kg.nurtelecom.com.subscriber.payload.response.SubscriberResponse;
import kg.nurtelecom.com.subscriber.entity.Subscriber;
import kg.nurtelecom.com.subscriber.entity.SubscriberStatus;
import kg.nurtelecom.com.subscriber.entity.Tariff;
import kg.nurtelecom.com.subscriber.exception.DuplicateEntityException;
import kg.nurtelecom.com.subscriber.exception.EntityNotFoundException;
import kg.nurtelecom.com.subscriber.mapper.SubscriberMapper;
import kg.nurtelecom.com.subscriber.repository.jpa.SubscriberRepository;
import kg.nurtelecom.com.subscriber.repository.jpa.TariffRepository;
import kg.nurtelecom.com.subscriber.service.SubscriberService;
import kg.nurtelecom.com.subscriber.service.base.AbstractBaseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SubscriberServiceImpl extends AbstractBaseService implements SubscriberService {

    private final SubscriberRepository subscriberRepository;
    private final TariffRepository tariffRepository;
    private final SubscriberMapper subscriberMapper;

    public SubscriberServiceImpl(
            SubscriberRepository subscriberRepository,
            TariffRepository tariffRepository,
            SubscriberMapper subscriberMapper
    ) {
        this.subscriberRepository = subscriberRepository;
        this.tariffRepository = tariffRepository;
        this.subscriberMapper = subscriberMapper;
    }

    @Override
    @Transactional
    public SubscriberResponse create(SubscriberCreateRequest request) {
        validatePhoneNumber(request.phoneNumber());
        validatePin(request.pin());


        if (subscriberRepository.existsByPhoneNumber(request.phoneNumber())) {
            throw new DuplicateEntityException("Subscriber with this phone number already exists");
        }

        if (request.email() != null && !request.email().isBlank() &&
                subscriberRepository.existsByEmail(request.email())) {
            throw new DuplicateEntityException("Subscriber with this email already exists");
        }

        Tariff tariff = tariffRepository.findById(request.tariffId())
                .orElseThrow(() -> new EntityNotFoundException("Tariff not found"));

        Subscriber subscriber = Subscriber.builder()
                .fullName(request.fullName())
                .phoneNumber(request.phoneNumber())
                .email(request.email())
                .pin(request.pin())
                .balance(BigDecimal.ZERO)
                .status(SubscriberStatus.ACTIVE)
                .photoPath(null)
                .tariff(tariff)
                .createdAt(LocalDateTime.now())
                .build();



        return subscriberMapper.toResponse(subscriberRepository.save(subscriber));
    }

    @Override
    public List<SubscriberResponse> getAll() {
        return subscriberRepository.findAll()
                .stream()
                .map(subscriberMapper::toResponse)
                .toList();
    }

    @Override
    public SubscriberResponse getById(Long id) {
        validateId(id);

        Subscriber subscriber = subscriberRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Subscriber not found"));

        return subscriberMapper.toResponse(subscriber);
    }

    @Override
    @Transactional
    public SubscriberResponse update(Long id, SubscriberUpdateRequest request) {
        validateId(id);
        validatePhoneNumber(request.phoneNumber());

        Subscriber subscriber = subscriberRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Subscriber not found"));

        if (!subscriber.getPhoneNumber().equals(request.phoneNumber())
                && subscriberRepository.existsByPhoneNumber(request.phoneNumber())) {
            throw new DuplicateEntityException("Subscriber with this phone number already exists");
        }

        if (request.email() != null && !request.email().isBlank()) {
            boolean emailChanged = subscriber.getEmail() == null || !subscriber.getEmail().equals(request.email());
            if (emailChanged && subscriberRepository.existsByEmail(request.email())) {
                throw new DuplicateEntityException("Subscriber with this email already exists");
            }
        }

        subscriber.setFullName(request.fullName());
        subscriber.setPhoneNumber(request.phoneNumber());
        subscriber.setEmail(request.email());

        return subscriberMapper.toResponse(subscriberRepository.save(subscriber));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        validateId(id);

        Subscriber subscriber = subscriberRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Subscriber not found"));

        subscriberRepository.delete(subscriber);
    }

    @Override
    @Transactional
    public SubscriberResponse changeTariff(Long subscriberId, Long tariffId) {
        validateId(subscriberId);
        validateId(tariffId);

        Subscriber subscriber = subscriberRepository.findById(subscriberId)
                .orElseThrow(() -> new EntityNotFoundException("Subscriber not found"));

        Tariff tariff = tariffRepository.findById(tariffId)
                .orElseThrow(() -> new EntityNotFoundException("Tariff not found"));

        subscriber.setTariff(tariff);

        return subscriberMapper.toResponse(subscriberRepository.save(subscriber));
    }
}