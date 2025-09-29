package com.example.phimnganchill.config.Exception;

import com.example.phimnganchill.filter.JwtAuthenticationFilter;
import com.example.phimnganchill.service.security.CustomOAuth2UserService;
import com.example.phimnganchill.service.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Autowired
    CustomOAuth2UserService customOAuth2UserService;
    @Autowired
    JwtService jwtService;
    @Autowired
    JwtAuthenticationFilter jwtAuthenticationFilter;
@Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                                .requestMatchers("/login", "/oauth2/**","/movies/**","/episode/**","/category/**").permitAll()
                                .requestMatchers("/admin/**", "/poster/**","/rootlink").hasRole("ADMIN")
                                .anyRequest().authenticated()
                )
                .oauth2Login(oauth -> oauth.userInfoEndpoint(info -> info.userService(customOAuth2UserService))
                        .successHandler((request, response, authentication) ->
                        {
                            OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
                            String email = oAuth2User.getAttribute("email");
                            String token = jwtService.generateToken(email);
                            System.out.println("token: " + token);

                            response.setContentType("application/json");
                            response.getWriter().write("{\"token\": \"" + token + "\"}");

                        })
                        ) .formLogin(form -> form.disable());
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

}
