package com.example.Ecomerce_AuthService.filter;

import com.example.Ecomerce_AuthService.service.CustomUserService;
import com.example.Ecomerce_AuthService.service.JwtService;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class Filter extends OncePerRequestFilter {

    private CustomUserService userService;
    private JwtService jwtService;
    private static  final Logger log = LoggerFactory.getLogger(Filter.class);

    public Filter(CustomUserService customUserService,JwtService jwtService){
        this.jwtService = jwtService;
        this.userService = customUserService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        log.info("jwt filter is executing now");
        String authHeader = request.getHeader("Authorization");

        if(authHeader!=null && authHeader.startsWith("Bearer")){
            String token = authHeader.substring(7);
            log.info("valid token not fetcing info");
            if(token!=null && SecurityContextHolder.getContext().getAuthentication()==null){

                try{
                    String email = jwtService.validateAndExtractClaims(token).getSubject();

                    UserDetails userDetails = userService.loadUserByUsername(email);

                    var authToken =
                            new UsernamePasswordAuthenticationToken(userDetails,null,
                                    userDetails.getAuthorities());
                    authToken.setDetails(new WebAuthenticationDetailsSource()
                            .buildDetails(request));

                    SecurityContextHolder.getContext().setAuthentication(authToken);
                    log.info("succesfully authetiated");

                }
                catch (JwtException | IllegalArgumentException | UsernameNotFoundException e){
                    SecurityContextHolder.clearContext();
                    log.warn("authetication failed : {} ",e.getMessage());
                }
            }
            log.info("succesffully moving to next filter");

        }
        log.info("auth header not found  passing to next chain");
        filterChain.doFilter(request,response);

    }
}
