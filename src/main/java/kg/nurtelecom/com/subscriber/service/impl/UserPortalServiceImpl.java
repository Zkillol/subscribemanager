package kg.nurtelecom.com.subscriber.service.impl;

import kg.nurtelecom.com.subscriber.entity.Subscriber;
import kg.nurtelecom.com.subscriber.entity.Tariff;
import kg.nurtelecom.com.subscriber.exception.EntityNotFoundException;
import kg.nurtelecom.com.subscriber.mapper.SubscriberMapper;
import kg.nurtelecom.com.subscriber.mapper.TariffMapper;
import kg.nurtelecom.com.subscriber.payload.response.SubscriberResponse;
import kg.nurtelecom.com.subscriber.payload.response.TariffResponse;
import kg.nurtelecom.com.subscriber.repository.jpa.SubscriberRepository;
import kg.nurtelecom.com.subscriber.repository.jpa.TariffRepository;
import kg.nurtelecom.com.subscriber.service.FileStorageService;
import kg.nurtelecom.com.subscriber.service.UserPortalService;
import kg.nurtelecom.com.subscriber.service.base.AbstractBaseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class UserPortalServiceImpl extends AbstractBaseService implements UserPortalService {

    private final SubscriberRepository subscriberRepository;
    private final TariffRepository tariffRepository;
    private final SubscriberMapper subscriberMapper;
    private final TariffMapper tariffMapper;
    private final FileStorageService fileStorageService;

    public UserPortalServiceImpl(
            SubscriberRepository subscriberRepository,
            TariffRepository tariffRepository,
            SubscriberMapper subscriberMapper,
            TariffMapper tariffMapper,
            FileStorageService fileStorageService
    ) {
        this.subscriberRepository = subscriberRepository;
        this.tariffRepository = tariffRepository;
        this.subscriberMapper = subscriberMapper;
        this.tariffMapper = tariffMapper;
        this.fileStorageService = fileStorageService;
    }

    @Override
    public SubscriberResponse getMyProfile(String username) {
        Subscriber subscriber = subscriberRepository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("Subscriber profile not found"));

        return subscriberMapper.toResponse(subscriber);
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
    public SubscriberResponse changeMyTariff(String username, Long tariffId) {
        validateId(tariffId);

        Subscriber subscriber = subscriberRepository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("Subscriber profile not found"));

        Tariff tariff = tariffRepository.findById(tariffId)
                .orElseThrow(() -> new EntityNotFoundException("Tariff not found"));

        subscriber.setTariff(tariff);

        return subscriberMapper.toResponse(subscriberRepository.save(subscriber));
    }

    @Override
    @Transactional
    public SubscriberResponse uploadMyPhoto(String username, MultipartFile file) {
        Subscriber subscriber = subscriberRepository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("Subscriber profile not found"));

        String filePath = fileStorageService.save(file);
        subscriber.setPhotoPath(filePath);

        return subscriberMapper.toResponse(subscriberRepository.save(subscriber));
    }
}