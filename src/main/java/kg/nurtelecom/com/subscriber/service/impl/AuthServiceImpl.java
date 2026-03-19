package kg.nurtelecom.com.subscriber.service.impl;

import kg.nurtelecom.com.subscriber.payload.request.LoginRequest;
import kg.nurtelecom.com.subscriber.payload.response.AuthResponse;
import kg.nurtelecom.com.subscriber.security.jwt.JwtService;
import kg.nurtelecom.com.subscriber.service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthServiceImpl(AuthenticationManager authenticationManager,
                           JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(),
                        request.password()
                )
        );

        String token = jwtService.generateToken(request.username());

        return new AuthResponse(token, "Bearer");
    }


}