package com.example.demo;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<User> getPersonsByCity(String city) {
        TypedQuery<User> query = entityManager.createQuery(
                "SELECT u FROM User u WHERE u.city = :city", User.class);
        query.setParameter("city", city);
        return query.getResultList();

    }
}

