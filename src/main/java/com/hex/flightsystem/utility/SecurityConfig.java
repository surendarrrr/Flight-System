package com.hex.flightsystem.utility;

import com.hex.flightsystem.service.MyUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain securedFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests((authorize) -> authorize
                        .requestMatchers(HttpMethod.POST, "/api/auth/passenger/sign-up").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/auth/generate/token").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/auth/login").authenticated()
                        .requestMatchers(HttpMethod.GET, "/flights").permitAll()
                        .requestMatchers(HttpMethod.GET, "/all/v2").hasAuthority("EMPLOYEE")


                        .requestMatchers(HttpMethod.GET, "/passenger/info/date").hasAnyAuthority("EMPLOYEE", "PASSENGER")
                        .requestMatchers(HttpMethod.GET, "/passenger/info/source/date").hasAnyAuthority("PASSENGER")
                        .requestMatchers(HttpMethod.GET, "/employee/airlineName").hasAnyAuthority("PASSENGER")
                        .requestMatchers(HttpMethod.GET, "/api/flight/seats").hasAnyAuthority("PASSENGER")
                        .requestMatchers(HttpMethod.GET, "/captain/info").hasAnyAuthority("EMPLOYEE", "PASSENGER")
                        .requestMatchers(HttpMethod.DELETE, "/{flightId}").hasAnyAuthority("EMPLOYEE", "PASSENGER")

                        .anyRequest()
                        .authenticated()
                )

        .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);


        //.httpBasic(Customizer.withDefaults());

        return http.build();

    }

//    @Bean
//    public UserDetailsService users() {
//        UserDetails employee = User.builder()
//                .username("johnwick")
//                .password("{noop}ilovemydog")
//                .roles("EMPLOYEE")
//                .build();
//        UserDetails passenger = User.builder()
//                .username("harrypotter")
//                .password("{noop}magic")
//                .roles("PASSENGER")
//                .build();
//        return new InMemoryUserDetailsManager(employee, passenger);
//    }



    @Bean
    public static PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }


    @Bean
    public AuthenticationManager authenticationManager(
            UserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder, MyUserDetailsService myUserDetailsService) {
        DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider(myUserDetailsService);
        authenticationProvider.setPasswordEncoder(passwordEncoder);

        return new ProviderManager(authenticationProvider);
    }

}
