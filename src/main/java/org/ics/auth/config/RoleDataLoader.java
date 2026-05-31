package org.ics.auth.config;

import org.ics.auth.entity.Role;
import org.ics.auth.repository.roleRepository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class RoleDataLoader implements CommandLineRunner {

    private final RoleRepository roleRepository;

    public RoleDataLoader(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(String... args) throws Exception
    {
        createRoleIfNotExists("ADMIN",
                "System Administrator");

        createRoleIfNotExists("CX",
                "Customer");;

    }

    private void createRoleIfNotExists(String roleNam, String description) {
        {
            if (!roleRepository.existsByRoleName(roleNam)) {
                Role role = new Role();
                role.setRoleName(roleNam);
                role.setDescription(description);
                roleRepository.save(role);
            }
        }
    }
}
