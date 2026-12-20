package ch.zhaw.clubpoints.security;

import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.DispatcherType;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import ch.zhaw.clubpoints.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final MemberRepository memberRepository;

    @Value("${clubpoints.frontend-origin}")
    private String frontendOrigin;

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
            .cors(cors -> cors.configurationSource(
                    corsConfigurationSource()))

            .csrf(csrf -> csrf.disable())

            .sessionManagement(session -> session
                    .sessionCreationPolicy(
                            SessionCreationPolicy.STATELESS))

            .authorizeHttpRequests(auth -> auth

                .dispatcherTypeMatchers(DispatcherType.ERROR)
                    .permitAll()

                // Admin only
                .requestMatchers(HttpMethod.GET,
                        "/api/members",
                        "/api/assignments",
                        "/api/assignments/job/*")
                    .hasRole("ADMIN")

                .requestMatchers(HttpMethod.POST,
                        "/api/members",
                        "/api/jobs",
                        "/api/assignments")
                    .hasRole("ADMIN")

                .requestMatchers(HttpMethod.PUT,
                        "/api/members/*",
                        "/api/jobs/*",
                        "/api/assignments/*/complete",
                        "/api/assignments/*/no-show")
                    .hasRole("ADMIN")

                // Admin and member
                .requestMatchers(HttpMethod.GET,
                        "/api/recommendations/me",
                        "/api/members/me",
                        "/api/members/*",
                        "/api/members/*/points",
                        "/api/jobs",
                        "/api/jobs/*",
                        "/api/assignments/*",
                        "/api/assignments/member/*",
                        "/api/replacement-requests",
                        "/api/replacement-requests/*",
                        "/api/replacement-requests/*/comments")
                    .hasAnyRole("ADMIN", "MEMBER")

                .requestMatchers(HttpMethod.POST,
                        "/api/replacement-requests",
                        "/api/replacement-requests/*/comments")
                    .hasAnyRole("ADMIN", "MEMBER")

                .requestMatchers(HttpMethod.PUT,
                        "/api/assignments/*/cancel",
                        "/api/replacement-requests/*/accept")
                    .hasAnyRole("ADMIN", "MEMBER")

                .anyRequest().denyAll()
            )

            .oauth2ResourceServer(oauth2 -> oauth2
                .jwt(jwt -> jwt.jwtAuthenticationConverter(token -> {

                    List<GrantedAuthority> authorities =
                            new ArrayList<>();

                    String subject = token.getSubject();

                    if (subject != null && !subject.isBlank()) {

                        memberRepository.findByAuth0Id(subject)
                            .ifPresent(member -> {

                                String role = member.getRole();

                                if ("ADMIN".equals(role)
                                        || "MEMBER".equals(role)) {

                                    authorities.add(
                                        new SimpleGrantedAuthority(
                                            "ROLE_" + role));
                                }
                            });
                    }

                    return new JwtAuthenticationToken(
                            token, authorities);
                }))
            );

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration =
                new CorsConfiguration();

        configuration.setAllowedOrigins(
                List.of(frontendOrigin));

        configuration.setAllowedMethods(
                List.of("GET", "POST", "PUT", "OPTIONS"));

        configuration.setAllowedHeaders(
                List.of("Authorization", "Content-Type", "Accept"));

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", configuration);

        return source;
    }
}