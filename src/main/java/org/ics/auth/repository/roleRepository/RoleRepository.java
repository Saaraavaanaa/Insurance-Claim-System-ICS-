package org.ics.auth.repository.roleRepository;

import org.ics.auth.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long>
{

    Role findByRoleName(String roleName);
    boolean existsByRoleName(String roleName);
}
