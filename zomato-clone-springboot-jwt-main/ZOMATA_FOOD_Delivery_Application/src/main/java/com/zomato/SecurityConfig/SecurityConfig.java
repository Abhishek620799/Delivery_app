package com.zomato.SecurityConfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.zomato.JwtAuth_Filter.JwtAuthFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtAuthFilter jwtAuthenticationFilter;

    @Autowired
    private CustomAuthenticationEntryPoint customAuthenticationEntryPoint;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                // Public endpoints
                .requestMatchers("/users/signup", "/users/login").permitAll()

                // ADMIN specific endpoints
                .requestMatchers("/admin/**").hasAuthority("ADMIN")

                // CRUD operations for Restaurants by ADMIN
                .requestMatchers(HttpMethod.POST, "/restaurants/addRestro").hasAuthority("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/restaurants/updateRestro").hasAuthority("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/restaurants/softDelete/**").hasAuthority("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/restaurants/hardDelete/**").hasAuthority("ADMIN")

                // CRUD operations for FoodItems by ADMIN
                .requestMatchers(HttpMethod.POST, "/food/add").hasAuthority("ADMIN")
                .requestMatchers(HttpMethod.POST, "/food/add-by-resto-name/**").hasAuthority("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/food/update/**").hasAuthority("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/food/delete/**").hasAuthority("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/food/softDelete/**").hasAuthority("ADMIN")

                // GET operations for Restaurants (ADMIN and OBSERVER)
                .requestMatchers(HttpMethod.GET, "/restaurants/all").hasAnyAuthority("ADMIN", "OBSERVER")
                .requestMatchers(HttpMethod.GET, "/restaurants/with-food/**").hasAnyAuthority("ADMIN", "OBSERVER")
                .requestMatchers(HttpMethod.GET, "/restaurants/id-by-name/**").hasAnyAuthority("ADMIN", "OBSERVER")

                // GET operations for FoodItems (ADMIN and OBSERVER)
                .requestMatchers(HttpMethod.GET, "/food/all").hasAnyAuthority("ADMIN", "OBSERVER")
                .requestMatchers(HttpMethod.GET, "/food/by-restaurant/**").hasAnyAuthority("ADMIN", "OBSERVER")

                // /users access
                .requestMatchers(HttpMethod.GET, "/users/**").hasAnyAuthority("ADMIN", "OBSERVER")
                .requestMatchers(HttpMethod.POST, "/users/**").hasAuthority("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/users/**").hasAuthority("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/users/**").hasAuthority("ADMIN")


                // All other requests require authentication
                .anyRequest().authenticated()
            )
            .exceptionHandling(e -> e
                    .authenticationEntryPoint(customAuthenticationEntryPoint)
            )
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean 
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
