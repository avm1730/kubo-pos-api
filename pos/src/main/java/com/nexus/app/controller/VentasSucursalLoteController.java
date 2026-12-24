package com.nexus.app.controller;
import com.nexus.app.servicio.LoteVentasSucursales;
import com.nexus.app.servicio.dto.VentasSucursalResponse;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@ApplicationScoped 
@Path("/lote")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VentasSucursalLoteController {


    @Inject 
    LoteVentasSucursales lote;

    @Path("/ventas")
    @GET 
    public VentasSucursalResponse getVentasPendientes(){
        return this.lote.lotePendienteVentas();
    }
    
    
}
