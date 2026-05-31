package org.ics.auth.service;

import org.ics.auth.dto.request.AuthRequest;
import org.ics.auth.dto.response.AuthCreateResponse;
import org.ics.auth.entity.LoginSession;
import org.ics.auth.entity.User;
import org.ics.auth.entity.UserRole;
import org.ics.auth.repository.loginSessionRepository.LoginSessionRepository;
import org.ics.auth.repository.userRepository.UserRepository;
import org.ics.auth.repository.userRoleRepository.UserRoleRepository;
import org.ics.utils.JWT;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Optional;
@Service
public class AuthService
{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserRoleRepository userRoleRepository;
    private final JWT jwtUtil;
    private final LoginSessionRepository loginSessionRepository;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, UserRoleRepository userRoleRepository, JWT jwtUtil, LoginSessionRepository loginSessionRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userRoleRepository = userRoleRepository;
        this.jwtUtil = jwtUtil;
        this.loginSessionRepository = loginSessionRepository;
    }

    public AuthCreateResponse login(AuthRequest request, String ipAddress, String deviceInfo) {
        String email = request.email();
        String password = request.password();

        Optional<User> user = userRepository.findByEmail(email);
        if (user == null || !passwordEncoder.matches(password,user.get().getPasswordHash() )) {
            throw new RuntimeException("Invalid email or password");
        }

        Optional<UserRole> userRole = userRoleRepository.findByUser(user.get());
        String role = userRole.get().getRole().getRoleName();
        String token = jwtUtil.generateToken(email, role);
        LoginSession session = new LoginSession();
        session.setUser(user.get());
        session.setExpiryTime(LocalDateTime.now().plusDays(1));
        session.setLoginTime(LocalDateTime.now());
        session.setJwtToken(token);
        session.setIpAddress(ipAddress);
        session.setDeviceInfo(deviceInfo);
        loginSessionRepository.save(session);

        return new AuthCreateResponse(token, "JWT",86400000L);
    }
}
