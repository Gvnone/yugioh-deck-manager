package be.kdg.yugioh.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableMethodSecurity
class SecurityConfig {
    @Bean
    PasswordEncoder bcrypt() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    @Order(1)
    SecurityFilterChain webApiSecurityFilterChain(final HttpSecurity security) {
        return security.securityMatcher("/api/**")
            .cors(Customizer.withDefaults())
            .authorizeHttpRequests(http -> http
                .requestMatchers(HttpMethod.OPTIONS, "/api/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/decks", "/api/decks/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/cards", "/api/cards/**").permitAll()
                // permitAll for the separate Client project (Week 10)
                .requestMatchers(HttpMethod.POST, "/api/decks/client").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/cards/client").permitAll()
                .requestMatchers("/api/duelists/**").permitAll()
                .anyRequest().authenticated())
            .exceptionHandling(handling -> handling.authenticationEntryPoint(
                new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)
            ))
            // CSRF disabled only for the separate Client project — these endpoints have no CSRF token
            .csrf(csrf -> csrf.ignoringRequestMatchers("/api/decks/client", "/api/cards/client"))
            .build();
    }

    @Bean
    public WebMvcConfigurer configurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(final CorsRegistry registry) {
                registry.addMapping("/api/decks")
                    .allowedOrigins("http://localhost:9000")
                    .allowedMethods("GET", "POST");
                registry.addMapping("/api/decks/**")
                    .allowedOrigins("http://localhost:9000")
                    .allowedMethods("GET", "POST");
                registry.addMapping("/api/decks/client")
                    .allowedOrigins("http://localhost:9000")
                    .allowedMethods("POST");
                registry.addMapping("/api/cards/client")
                    .allowedOrigins("http://localhost:9000")
                    .allowedMethods("POST");
                registry.addMapping("/api/cards")
                    .allowedOrigins("http://localhost:9000")
                    .allowedMethods("GET");
                registry.addMapping("/api/duelists/**")
                    .allowedOrigins("http://localhost:9000")
                    .allowedMethods("GET", "PATCH");
            }
        };
    }

    @Bean
    @Order(2)
    SecurityFilterChain securityFilterChain(final HttpSecurity security) {
        return security.authorizeHttpRequests(http -> http
                .requestMatchers("/login", "/register").permitAll()
                .requestMatchers(HttpMethod.GET, "/").permitAll()
                .requestMatchers(HttpMethod.GET, "/decks/**", "/duelists/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/webjars/**", "/js/**", "/css/**", "/image/**").permitAll()
                .anyRequest().authenticated())
            .formLogin(login -> login.loginPage("/login").permitAll())
            .build();
    }
}
