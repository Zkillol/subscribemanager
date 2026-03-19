package kg.nurtelecom.com.subscriber.service.impl;

import kg.nurtelecom.com.subscriber.payload.request.CreateTariffRequest;
import kg.nurtelecom.com.subscriber.payload.response.TariffResponse;
import kg.nurtelecom.com.subscriber.entity.Tariff;
import kg.nurtelecom.com.subscriber.exception.DuplicateEntityException;
import kg.nurtelecom.com.subscriber.exception.EntityNotFoundException;
import kg.nurtelecom.com.subscriber.mapper.TariffMapper;
import kg.nurtelecom.com.subscriber.repository.jpa.TariffRepository;
import kg.nurtelecom.com.subscriber.service.TariffService;
import kg.nurtelecom.com.subscriber.service.base.AbstractBaseService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TariffServiceImpl extends AbstractBaseService implements TariffService {

    private final TariffRepository tariffRepository;
    private final TariffMapper tariffMapper;

    public TariffServiceImpl(TariffRepository tariffRepository, TariffMapper tariffMapper) {
        this.tariffRepository = tariffRepository;
        this.tariffMapper = tariffMapper;
    }

    @Override
    public TariffResponse create(CreateTariffRequest request) {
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
    public List<TariffResponse> getAll() {
        return tariffRepository.findAll()
                .stream()
                .map(tariffMapper::toResponse)
                .toList();
    }

    @Override
    public TariffResponse getById(Long id) {
        validateId(id);

        Tariff tariff = tariffRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tariff not found"));

        return tariffMapper.toResponse(tariff);
    }
}