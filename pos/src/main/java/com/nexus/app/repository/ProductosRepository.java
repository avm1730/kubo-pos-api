package com.nexus.app.repository;

import java.util.Optional;

import com.nexus.app.entidades.ProductoEntidad;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped 
public class ProductosRepository extends NexusCrud<ProductoEntidad>{

    public ProductosRepository(Class<ProductoEntidad> entityClass) {
        super(entityClass);
        //TODO Auto-generated constructor stub
    }

    public Optional<ProductoEntidad> buscarPorCodigo(String codigo){
		
		String query="SELECT p FROM ProductoEntidad p WHERE p.codigoBarra =:codigo";
		return this.em.createQuery(query,ProductoEntidad.class)
				.setParameter("codigo",codigo)
				.getResultStream()
				.findFirst();
		
	}
	

    
}
