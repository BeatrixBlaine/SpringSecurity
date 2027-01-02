package com.springsecuritycourse.mysecurityapp.config;

import com.springsecuritycourse.mysecurityapp.exception.CustomAccessDeniedHandler;
import com.springsecuritycourse.mysecurityapp.exception.CustomAuthenticationEntryPoint;
import com.springsecuritycourse.mysecurityapp.filter.*;
import jakarta.servlet.http.HttpServletRequest;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.password.CompromisedPasswordChecker;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.password.HaveIBeenPwnedRestApiPasswordChecker;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

import java.util.Arrays;
import java.util.Collections;

@Configuration
public class SecurityConfig {

    @Value("${frontend.url}")
    private String frontendUrl;

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {

        CsrfTokenRequestAttributeHandler csrfTokenRequestAttributeHandler = new CsrfTokenRequestAttributeHandler();

        http.csrf(configurer ->
                configurer
                        .csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())
                        .csrfTokenRequestHandler(csrfTokenRequestAttributeHandler)
                        .ignoringRequestMatchers("/api/contact","/api/register", "/api/login")
        );

        http
                // STATEFUL
                .addFilterAfter(new CsrfCookieFilter(), BasicAuthenticationFilter.class);
                // .addFilterBefore(new RequestValidationBeforeFilter(), BasicAuthenticationFilter.class)
                // .addFilterAfter(new AuthoritiesLoggingFilter(), BasicAuthenticationFilter.class)

                // JWT
                // .addFilterAfter(new JWTTokenGeneratorFilter(jwtSecret), BasicAuthenticationFilter.class)
                // .addFilterBefore(new JWTTokenValidationFilter(jwtSecret), BasicAuthenticationFilter.class);


        http.sessionManagement(configurer ->
                configurer
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        );

        http.cors(configurer ->
                configurer
                        .configurationSource(new CorsConfigurationSource() {
                            @Override
                            public @Nullable CorsConfiguration getCorsConfiguration(HttpServletRequest request) {

                                CorsConfiguration config = new CorsConfiguration();
                                config.setAllowedOrigins(Collections.singletonList(frontendUrl));
                                config.setAllowedMethods(Collections.singletonList("*"));
                                config.setAllowCredentials(true);
                                config.setAllowedHeaders(Collections.singletonList("*"));
                                config.setExposedHeaders(Arrays.asList("Authorization"));
                                config.setMaxAge(3600L);

                                return config;
                            }
                        })
        );

        /* STATEFUL cors config
        http.cors(configurer ->
                configurer
                        .configurationSource(new CorsConfigurationSource() {
                            @Override
                            public @Nullable CorsConfiguration getCorsConfiguration(HttpServletRequest request) {

                                CorsConfiguration config = new CorsConfiguration();
                                config.setAllowedOrigins(Collections.singletonList(frontendUrl));
                                config.setAllowedMethods(Collections.singletonList("*"));
                                config.setAllowCredentials(true);
                                config.setAllowedHeaders(Collections.singletonList("*"));
                                config.setMaxAge(3600L);

                                return config;
                            }
                        })
        ); */

        /* STATEFUL
        http.sessionManagement(configurer ->
                configurer
                        .invalidSessionUrl("/invalidSession")
                        .sessionCreationPolicy(SessionCreationPolicy.ALWAYS)
        ); */

        /* STATEFUL: Automatically stored authentication object in SecurityContext if there's successful authentication
        http.securityContext(configurer ->
                configurer
                        .requireExplicitSave(false)
        ); */

        http.authorizeHttpRequests(configurer ->
                configurer
                        .requestMatchers("/api/register", "/invalidSession", "/login/**", "/api/notices", "/api/contact", "/api/login").permitAll()
                        .requestMatchers("/api/myAccount").hasAuthority("VIEWACCOUNT")
                        .requestMatchers("/api/myBalance").hasAuthority("VIEWBALANCE")
                        .requestMatchers("/api/myLoans").authenticated() // hasAuthority("VIEWLOANS")
                        .requestMatchers("/api/myCards").hasAuthority("VIEWCARDS")
                        .requestMatchers("/api/user").authenticated()
                );

        http.formLogin(Customizer.withDefaults());
        http.httpBasic(configurer ->
                configurer
                        .authenticationEntryPoint(new CustomAuthenticationEntryPoint())
                );
        http.exceptionHandling(configurer ->
                configurer
                        .accessDeniedHandler(new CustomAccessDeniedHandler()));

        return http.build();
    }

    // Password Encoder
    /* @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    // Checks if password have been compromised, and suggest user to change the password
    @Bean
    public CompromisedPasswordChecker compromisedPasswordChecker() {
        return new HaveIBeenPwnedRestApiPasswordChecker();
    }

    @Bean
    public AuthenticationManager authenticationManager(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder){

        CustomAuthenticationProvider authenticationProvider = new CustomAuthenticationProvider(userDetailsService, passwordEncoder);
        ProviderManager providerManager = new ProviderManager(authenticationProvider);
        providerManager.setEraseCredentialsAfterAuthentication(false);

        return providerManager;
    }

    // InMemoryUserDetailsManager
    /* @Bean
    public UserDetailsService userDetailsService() {

        UserDetails user = User.withUsername("icad").password("{noop}12345").authorities("read").build();
        UserDetails admin = User.withUsername("admin").password("{bcrypt}$2a$12$SXPB4y./VObqKoytywYi8OU4ozTT/Z3hmOCdcJB9.3Ztj9jbxlDzq").authorities("admin").build();

        return new InMemoryUserDetailsManager(user, admin);
    } */

    // JdbcUsersDetailsManager
    /* @Bean
    public UserDetailsService userDetailsService(DataSource dataSource) {
        return new JdbcUserDetailsManager(dataSource);
    } */
}
