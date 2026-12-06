package com.example.Ecomerce_AuthService;

import com.example.Ecomerce_AuthService.filter.Filter;
import com.example.Ecomerce_AuthService.service.JwtService;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.juli.logging.LogFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final Filter filter;

    private static  final Logger log = LoggerFactory.getLogger(SecurityConfig.class);

    public SecurityConfig(Filter filter){
        this.filter = filter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity){
        return httpSecurity
                .csrf(c->c.disable())
                .sessionManagement(s->
                        s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth->
                        auth.requestMatchers("/api/v1/auth/**").permitAll()

                                .anyRequest().permitAll())
                .exceptionHandling(ex->
                        ex.authenticationEntryPoint(
                                (request,response,exception)->{
                                    log.warn("unauthorized request : {} {} - {}",request.getMethod(),request.getRequestURI(),exception.getMessage());
                                    response.sendError(HttpServletResponse.SC_UNAUTHORIZED,"unauthrozid");
                                })
                                .accessDeniedHandler(((request, response, accessDeniedException) ->
                                {
                                    log.warn("Access denied : {} {} - {}",request.getMethod(),request.getRequestURI(),accessDeniedException.getMessage());
                                    response.sendError(HttpServletResponse.SC_FORBIDDEN,"Access Denied");
                                })))

                .addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class)
                .build();

    }


    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }


    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration){
        return configuration.getAuthenticationManager();
    }

}
