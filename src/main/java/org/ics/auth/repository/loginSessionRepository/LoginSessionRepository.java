package org.ics.auth.repository.loginSessionRepository;

import org.ics.auth.entity.LoginSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LoginSessionRepository  extends JpaRepository<LoginSession,Long>
{
    Optional<LoginSession> findByJwtToken(String token);
}
