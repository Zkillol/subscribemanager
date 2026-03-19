package kg.nurtelecom.com.subscriber.service;

import kg.nurtelecom.com.subscriber.payload.request.LoginRequest;
import kg.nurtelecom.com.subscriber.payload.response.AuthResponse;

public interface AuthService {
    AuthResponse login(LoginRequest request);

}