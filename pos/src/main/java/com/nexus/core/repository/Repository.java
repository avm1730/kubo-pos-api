package com.nexus.core.repository;

import java.util.List;

public interface Repository<T> {

    T save(T entity);

    T update(T entity);

    T findById(Object entityId);

    void delete(T entity);

    List<T> findAll();
    
}
