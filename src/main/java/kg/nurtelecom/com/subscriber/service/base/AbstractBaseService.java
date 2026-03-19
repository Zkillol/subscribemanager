package kg.nurtelecom.com.subscriber.service.base;

import kg.nurtelecom.com.subscriber.exception.EntityNotFoundException;
import kg.nurtelecom.com.subscriber.exception.InvalidPhoneNumberException;
import kg.nurtelecom.com.subscriber.exception.InvalidPinException;

public abstract class AbstractBaseService {
    private static final String PHONE_REGEX = "^\\+996(500|501|502|503|504|505|507|508|509" +
                                                       "550|551|552|553|554|555|556|557|558|559" +
                                                        "700|701|702|703|704|705|706|707|708|709" +
                                                        "770|771|772|773|774|775|776|777|778|779)\\d{6}$";
    private static final String PIN_REGEX = "^\\d{14}$";

    protected void validateId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid id");
        }
    }

    protected void checkUpdatedRows(int updatedRows, String message) {
        if (updatedRows == 0) {
            throw new EntityNotFoundException(message);
        }
    }

    protected void validatePhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new InvalidPhoneNumberException("Phone number is required");
        }

        if (!phoneNumber.matches(PHONE_REGEX)) {
            throw new InvalidPhoneNumberException("Invalid O! phone number");
        }
    }

    protected void validatePin(String pin) {
        if (pin == null || pin.isBlank()) {
            throw new InvalidPinException("PIN is required");
        }

        if (!pin.matches(PIN_REGEX)) {
            throw new InvalidPinException("Invalid PIN");
        }
    }
}