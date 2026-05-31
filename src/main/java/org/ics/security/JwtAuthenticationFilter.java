package org.ics.security;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.ics.auth.repository.loginSessionRepository.LoginSessionRepository;
import org.ics.auth.repository.userRepository.UserRepository;
import org.ics.utils.JWT;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.ics.auth.entity.User;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JWT jwtUtil;
    private final UserRepository userRepository;
    private final LoginSessionRepository loginSessionRepository;

    public JwtAuthenticationFilter(
            JWT jwtUtil,
            UserRepository userRepository, LoginSessionRepository loginSessionRepository
    ) {
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
        this.loginSessionRepository = loginSessionRepository;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String authHeader =
                request.getHeader("Authorization");

        if(authHeader != null &&
                authHeader.startsWith("Bearer ")) {

            String token =
                    authHeader.substring(7);

            try {

                Claims claims = jwtUtil.validateToken(token);

                String email = jwtUtil.extractEmail(token);

                Optional<User> user = userRepository.findByEmail(email);

                loginSessionRepository.findByJwtToken(token).orElseThrow(()->new RuntimeException(("Please login again")));


                if(user.get() == null) {

                    response.setStatus(
                            HttpServletResponse.SC_UNAUTHORIZED
                    );

                    response.getWriter()
                            .write("User not found");

                    return;
                }

                // OPTIONAL:
                // take role from DB instead of JWT

                String role =
                        claims.get("role", String.class);

                List<SimpleGrantedAuthority> authorities =
                        List.of(
                                new SimpleGrantedAuthority(
                                        "ROLE_" + role
                                )
                        );

                Authentication auth =
                        new UsernamePasswordAuthenticationToken(
                                email,
                                null,
                                authorities
                        );

                SecurityContextHolder
                        .getContext()
                        .setAuthentication(auth);

            } catch (Exception e) {

                response.setStatus(
                        HttpServletResponse.SC_UNAUTHORIZED
                );

                response.getWriter()
                        .write("Invalid Token");

                return;
            }
        }

        filterChain.doFilter(request, response);
    }
}
