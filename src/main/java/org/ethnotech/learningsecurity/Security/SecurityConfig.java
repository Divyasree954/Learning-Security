package org.ethnotech.learningsecurity.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public SecurityFilterChain sfc(HttpSecurity http){
       http.csrf(Customizer -> Customizer.disable());
       http.authorizeHttpRequests(auth->auth.anyRequest().authenticated());
       http.httpBasic(Customizer.withDefaults());
       http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
       return http.build();
    }

}
