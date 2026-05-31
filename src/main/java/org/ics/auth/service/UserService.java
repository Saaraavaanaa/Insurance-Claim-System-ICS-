package org.ics.auth.service;

import org.ics.auth.dto.request.UserCreateRequest;
import org.ics.auth.dto.response.UserGetResponse;
import org.ics.auth.dto.response.UserCreateResponse;
import org.ics.auth.entity.Role;
import org.ics.auth.entity.User;
import org.ics.auth.entity.UserRole;
import org.ics.auth.repository.roleRepository.RoleRepository;
import org.ics.auth.repository.userRepository.UserRepository;
import org.ics.auth.repository.userRoleRepository.UserRoleRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    public UserService(UserRepository userRepository, UserRoleRepository userRoleRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.userRoleRepository = userRoleRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserCreateResponse createUser(UserCreateRequest request, String requestURI) {
        User user = new User();

        user.setFirstName(request.first_name());
        user.setLastName(request.last_name());
        user.setEmail(request.email());
        String password = request.password();
        String encodedPassword = passwordEncoder.encode(password);

        user.setPasswordHash(encodedPassword);
        user.setAccountStatus("ACTIVE");
        User saveuser = userRepository.save(user);
        if (saveuser != null) {
            Role role = new Role();
            if(requestURI.contains("/admin")){
                role = roleRepository.findByRoleName("ADMIN");
            } else if(requestURI.contains("/cx")){
                role = roleRepository.findByRoleName("CX");

            }
            UserRole userRole = new UserRole();
            userRole.setUser(saveuser);
            userRole.setRole(role);
            userRoleRepository.save(userRole);
            return new UserCreateResponse(saveuser.getUser(), saveuser.getFirstName(), saveuser.getEmail(), saveuser.getLastName(), saveuser.getAccountStatus());

        } else {
            throw new RuntimeException("Failed to create user");
        }

    }
    public UserGetResponse getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        return new UserGetResponse(user.getUser(), user.getFirstName(), user.getEmail(), user.getLastName(), user.getAccountStatus(), userRoleRepository.findByUser(user).get().getRole().getRoleName());
    }
    public List<UserGetResponse> getUsersByStatus(String status) {
        List<User> users = userRepository.findByAccountStatus(status);

        List<UserGetResponse> responseList = new ArrayList<>();

        for(User u : users) {

            String role = userRoleRepository.findByUser(u).get().getRole().getRoleName();

            UserGetResponse response =
                    new UserGetResponse(
                            u.getUser(),
                            u.getFirstName(),
                            u.getEmail(),
                            u.getLastName(),
                            u.getAccountStatus(),
                            role
                    );

            responseList.add(response);
        }

        return responseList;
    }
}