package com.doc.librarydoc.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Component
public class JwtRequestFilter extends OncePerRequestFilter {
   private Logger logger = LoggerFactory.getLogger(this.getClass());
   private JwtService jwtService;
   private UserDetailsService userDetailsService;

   public JwtRequestFilter(JwtService jwtService, UserDetailsService userDetailsService) {
       this.jwtService = jwtService;
       this.userDetailsService = userDetailsService;
   }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
    String authHeader = request.getHeader("Authorization");
    String jwtToken = null;
    String username = null;
    if (authHeader != null && authHeader.startsWith("Bearer ")) {
        jwtToken = authHeader.substring(7);
        username = jwtService.getUsernameFromToken(jwtToken);
    }
    if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
        UserDetails userN = userDetailsService.loadUserByUsername(username);
        if(jwtService.validateToken(jwtToken)){
            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userN, null, userN.getAuthorities());
            authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(authentication);

        }
    }
    filterChain.doFilter(request, response);
    }
}
