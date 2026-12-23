package com.nexus.app.controller;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nexus.app.servicio.ReportesServicio;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@ApplicationScoped
@Path("/pos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class Prueba {

    public static class ItemPrueba {
        private final String concepto;
        private final BigDecimal monto;

        public ItemPrueba(String concepto, BigDecimal monto) {
            this.concepto = concepto;
            this.monto = monto;
        }

        public String getConcepto() { return concepto; }
        public BigDecimal getMonto() { return monto; }
    }

    @Inject
    ReportesServicio reportesServicio;

    @GET
    public String getPrueba() {
        return "{\"message\": \"Hello from Prueba\"}";
        
    }

    @GET
    @Path("/reporte")
    @Produces("application/pdf")
    public Response generarReporte() {
        Map<String, Object> parametros = new HashMap<>();
        parametros.put("TITULO", "Reporte de Prueba");
        parametros.put("FOLIO", "12345");
        List<ItemPrueba> items = List.of(
                new ItemPrueba("Producto de prueba A", new BigDecimal("100.00")),
                new ItemPrueba("Producto de prueba B", new BigDecimal("50.50"))
            );

        // Lógica para llenar los parámetros y detalles
         byte[] pdf = reportesServicio.generarPdf(parametros, items);

return Response.ok(pdf)
                .header("Content-Disposition", "inline; filename=\"reporte.pdf\"")
                .build();

}
}
