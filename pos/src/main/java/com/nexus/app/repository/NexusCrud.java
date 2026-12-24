package com.nexus.app.repository;

import java.util.List;

import com.nexus.core.repository.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaQuery;

public abstract class NexusCrud<T> implements Repository<T>{
    

	private final Class<T> entityClass;
	
	public NexusCrud(Class<T> entityClass) {
        this.entityClass = entityClass;
    }
	
	
	@PersistenceContext(unitName = "PandaSql")
    protected EntityManager em;
    
    
    @Override
    public T save(T entity) {
        em.persist(entity);
        return entity;
    }

    @Override
    public T update(T entity) {
        em.merge(entity);
        return entity;
    }

    @Override
    public T findById(Object entityId) {
        return em.find(entityClass, entityId);
    }

    @Override
    public void delete(T entity) {
        em.remove(em.merge(entity));
    }

    @Override
    public List<T> findAll() {
        CriteriaQuery<T> cq = (CriteriaQuery<T>) em.getCriteriaBuilder().createQuery();
        cq.select(cq.from(entityClass));
        return em.createQuery(cq).getResultList();
    }

}
