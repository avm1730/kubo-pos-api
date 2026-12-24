package com.nexus.app.transaccional;

import java.util.List;
import java.util.Optional;

import com.nexus.app.entidades.ProductoEntidad;
import com.nexus.app.repository.ProductosRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

/**
 * ProductoTransactional
 */

@ApplicationScoped 
public class ProductoTransactional {

    	@Inject
	private ProductosRepository repo;

    @Transactional
	public void guardarProducto(ProductoEntidad entidad) {
		this.repo.save(entidad);
	}
	
	@Transactional
	public Optional<ProductoEntidad> obtenerProductoPorCodigo(String codigo) {
		return this.repo.buscarPorCodigo(codigo);
	}
	
	@Transactional 
	public List<ProductoEntidad> obtenerTodosLosProductos(){
		return this.repo.findAll();
	}

}
