package org.ics.auth.repository.userRoleRepository;

import org.ics.auth.entity.Role;
import org.ics.auth.entity.User;
import org.ics.auth.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRoleRepository extends JpaRepository<UserRole, Long>
{
    Optional<UserRole> findByUser(User user);
}
