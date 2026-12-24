package com.nexus.app.servicio;

import java.util.UUID;

import org.jboss.logging.Logger;

import jakarta.enterprise.context.ApplicationScoped;
import org.jboss.logging.MDC;


@ApplicationScoped 
public class GeneradorLotesCodigo {
    private static final Logger LOG = Logger.getLogger(GeneradorLotesCodigo.class);

    public String generarCodigoLote() {
        // Genera un código de lote único utilizando UUID
        return java.util.UUID.randomUUID().toString();
    }


    public String generarTrazaLote() {
        String traceId = UUID.randomUUID().toString();
        MDC.put("traceId", traceId);
        LOG.infof("Generando traza para el lote: %s", traceId);
        try{
            return traceId;

        }finally{
            MDC.remove("traceId");

        }
        // Aquí se puede implementar la lógica para generar la traza del lote
    }
    
}
