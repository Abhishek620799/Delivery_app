package com.zomato.JwtAuth_Filter;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.zomato.CustomAuthentication.CustomAuthenticationToken;
import com.zomato.JwtUtil.JwtUtil;
import com.zomato.UserDetailsService.CustomUserDetailService;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtService;

    @Autowired
    private CustomUserDetailService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String header = request.getHeader("Authorization");
        String token = null;
        String extractUsername = null;

        if (header != null && header.startsWith("Bearer ")) {
            token = header.substring(7);
            try {
                // extractUsername from token (will decode base64 inside JwtUtil)
                extractUsername = jwtService.extractUsername(token);
            } catch (ExpiredJwtException e) {
                SecurityContextHolder.clearContext();
                throw e;
            } catch (JwtException e) {
                SecurityContextHolder.clearContext();
                throw e;
            }
        }

        if (extractUsername != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            try {
                UserDetails userDetails = userDetailsService.loadUserByUsername(extractUsername);

                if (jwtService.isTokenValid(token, userDetails.getUsername())) {
                    CustomAuthenticationToken authentication = new CustomAuthenticationToken(
                            userDetails, null, userDetails.getAuthorities(), "MyExtraInfo");
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            } catch (UsernameNotFoundException e) {
                SecurityContextHolder.clearContext();
                throw e;
            } catch (ExpiredJwtException e) {
                SecurityContextHolder.clearContext();
                throw e;
            } catch (JwtException e) {
                SecurityContextHolder.clearContext();
                throw e;
            }
        }

        filterChain.doFilter(request, response);
    }
}
