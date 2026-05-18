package com.akayxn.guff.configuration;

import com.akayxn.guff.model.User;
import com.akayxn.guff.service.JwtService;
import com.akayxn.guff.service.UserDetailsServiceImpl;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Configuration
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserDetailsServiceImpl UserDetailsService;


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");

        if(authHeader == null || !authHeader.contains("Bearer ")){
            filterChain.doFilter(request,response);
            return;
        }

        var token = authHeader.substring(7);

        String email = jwtService.getEmailFromToken(token);

       var loadedUser = UserDetailsService.loadUserByUsername(email);

       var isValid = jwtService.isValidToken((User) loadedUser,token);

       if(isValid){
           UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(loadedUser,null,loadedUser.getAuthorities());

           authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

           SecurityContextHolder.getContext().setAuthentication(authToken);
       }
       filterChain.doFilter(request,response);
    }
}
