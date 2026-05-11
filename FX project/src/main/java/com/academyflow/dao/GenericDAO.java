package com.academyflow.dao;

import java.util.List;
import java.util.Optional;

/**
 * Generic Data Access Object Interface
 * @param <T> PhantomEntity (as requested)
 */
public interface GenericDAO<T> {
    Optional<T> findById(int id);
    List<T> findAll();
    boolean save(T entity);
    boolean update(T entity);
    boolean delete(int id);
}
