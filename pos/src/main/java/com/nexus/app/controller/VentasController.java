package com.nexus.app.controller;

import com.nexus.app.servicio.VentasServicio;
import com.nexus.app.servicio.dto.ProductoDto;
import com.nexus.app.servicio.dto.VentaDto;
import com.nexus.app.servicio.dto.VentasSucursalResponse;

import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@ApplicationScoped
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path("/ventas")
public class VentasController {

    @Inject
	VentasServicio vetasServicio;

	@GET
	@Path("/producto")
	public ProductoDto buscarProductoVenta(ProductoDto response) {

		return this.vetasServicio.buscarProducto(response.getCodigoBarraProducto(), response.getCantidadProducto());

	}
	
	@POST
	public VentasSucursalResponse generarVenta(VentaDto venta) {
		return this.vetasServicio.guardarVenta(venta);
		
	}
	
    
}
