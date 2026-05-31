package org.ics.auth.repository.userRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.ics.auth.entity.User;

import java.util.List;

public class UserRepositoryImp
        implements UserRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<User> findByAccountStatus(
            String status
    ) {

        String jpql = """
                SELECT u
                FROM User u
                WHERE u.accountStatus = :status
                """;

        TypedQuery<User> query =
                entityManager.createQuery(
                        jpql,
                        User.class
                );

        query.setParameter(
                "status",
                status
        );

        return query.getResultList();
    }
}