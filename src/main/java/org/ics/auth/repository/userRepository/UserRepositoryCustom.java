package org.ics.auth.repository.userRepository;

import org.ics.auth.entity.User;
import java.util.List;

public interface UserRepositoryCustom {

    List<User> findByAccountStatus(String status);

}