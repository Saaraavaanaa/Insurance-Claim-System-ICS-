package org.ics.auth.config;

import org.ics.auth.entity.Role;
import org.ics.auth.entity.User;
import org.ics.auth.entity.UserRole;
import org.ics.auth.repository.roleRepository.RoleRepository;
import org.ics.auth.repository.userRepository.UserRepository;
import org.ics.auth.repository.userRoleRepository.UserRoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;


@Component
@Order(2)
public class UserDataLoader implements CommandLineRunner
{
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserDataLoader(UserRepository userRepository, RoleRepository roleRepository, UserRoleRepository userRoleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.userRoleRepository = userRoleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {

        System.out.println("Loading Users...");

        // Create CX Role if not exists
        Role cxRole = roleRepository.findByRoleName("CX");

        if (cxRole == null) {

            cxRole = new Role();

            cxRole.setRoleName("CX");
            cxRole.setDescription("Customer");

            cxRole = roleRepository.save(cxRole);

            System.out.println("CX Role Created");
        }

        // Create Users
        for (int i = 1; i <= 10; i++) {

            String email =
                    "cxuser" + i + "@example.com";

            boolean exists =
                    userRepository.existsByEmail(email);

            if (!exists) {

                User user = new User();

                user.setFirstName("CX");
                user.setLastName("User" + i);

                user.setEmail(email);

                user.setPasswordHash(
                        passwordEncoder.encode("123456")
                );

                user.setAccountStatus("ACTIVE");

                User savedUser =
                        userRepository.save(user);

                // Assign Role
                UserRole userRole = new UserRole();

                userRole.setUser(savedUser);
                userRole.setRole(cxRole);

                userRoleRepository.save(userRole);

                System.out.println(
                        "Created User : " + email
                );

            } else {

                System.out.println(
                        "User Already Exists : " + email
                );
            }
        }

        System.out.println("User Loading Completed");
    }



}
