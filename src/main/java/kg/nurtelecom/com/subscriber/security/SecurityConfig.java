package kg.nurtelecom.com.subscriber.security;

import kg.nurtelecom.com.subscriber.security.jwt.filter.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .httpBasic(Customizer.withDefaults())
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/",
                                "/login",
                                "/dashboard",
                                "/admin/users",
                                "/admin/tariffs",
                                "/manager/users",
                                "/manager/tariffs",
                                "/user/profile",
                                "/user/tariffs",
                                "/css/**",
                                "/js/**",
                                "/images/**"
                        ).permitAll()

                        .requestMatchers("/uploads/**").denyAll()

                        .requestMatchers(HttpMethod.POST, "/api/auth/login").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/auth/me").authenticated()

                        .requestMatchers(HttpMethod.GET, "/api/admin/users/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/admin/tariffs/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/admin/tariffs/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/admin/tariffs/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/manager/users/**").hasAnyRole("MANAGER", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/manager/tariffs/**").hasAnyRole("MANAGER", "ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/user/profile").hasRole("USER")
                        .requestMatchers(HttpMethod.GET, "/api/user/tariffs/**").hasRole("USER")
                        .requestMatchers(HttpMethod.PATCH, "/api/user/tariffs/**").hasRole("USER")

                        .requestMatchers(HttpMethod.POST, "/api/subscribers/my/photo").hasRole("USER")
                        .requestMatchers(HttpMethod.DELETE, "/api/subscribers/my/photo").hasRole("USER")
                        .requestMatchers(HttpMethod.GET, "/api/subscribers/my/photo").hasRole("USER")
                        .requestMatchers(HttpMethod.GET, "/api/subscribers/*/photo").hasAnyRole("ADMIN", "MANAGER")

                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authenticationConfiguration
    ) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }
}