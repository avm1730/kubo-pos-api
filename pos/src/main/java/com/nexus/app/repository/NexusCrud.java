package com.nexus.app.repository;

import java.util.List;

import com.nexus.core.repository.Repository;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaQuery;

public abstract class NexusCrud<T> implements Repository<T>{
    
private final Class<T> entityClass;

    @Inject
    protected EntityManager em;

    protected NexusCrud() {
        this.entityClass = null; // solo si Arc/CDI exige proxy sin args
    }

    protected NexusCrud(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    @Override
    public T save(T entity) {
        em.persist(entity);
        return entity;
    }

    @Override
    public T update(T entity) {
        return em.merge(entity);
    }

    @Override
    public T findById(Object entityId) {
        return em.find(entityClass, entityId);
    }

    @Override
    public void delete(T entity) {
        if (entity == null) return;
        em.remove(em.contains(entity) ? entity : em.merge(entity));
    }

    @Override
    public List<T> findAll() {
        CriteriaQuery<T> cq = em.getCriteriaBuilder().createQuery(entityClass);
        cq.select(cq.from(entityClass));
        return em.createQuery(cq).getResultList();
    }

}
