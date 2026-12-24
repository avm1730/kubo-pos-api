package com.nexus.app.servicio;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.nexus.app.entidades.VentaDetalleEntidad;
import com.nexus.app.entidades.data.EstatusVentaEnum;
import com.nexus.app.repository.VentasDetalleRepository;
import com.nexus.app.servicio.dto.VentasSucursalResponse;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.jboss.logging.Logger;

@ApplicationScoped 
public class LoteVentasSucursales {


     private static final Logger LOG = Logger.getLogger(LoteVentasSucursales.class);
    
    @Inject 
    VentasDetalleRepository ventasRepo;

    @Inject 
    GeneradorLotesCodigo generadorLotesCodigo;
    
    List<Long> idsAfectadosOperacionDiaria=new ArrayList<Long>();

    public VentasSucursalResponse lotePendienteVentas(){
         VentasSucursalResponse response=new VentasSucursalResponse();

        
        List<VentaDetalleEntidad> ventasPendientes=this.ventasRepo.buscarPendientes();
        LOG.infof("Lote polizas iniciado pendientesEncontradas=%d", ventasPendientes.size());

        BigDecimal totalLote = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal subtotalLote = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal ivaLote = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_EVEN);
       int procesadas = 0;

       for(VentaDetalleEntidad venta:ventasPendientes){
        if (venta == null || venta.getTotalVenta() == null) {
    LOG.warnf("Venta pendiente omitida por totalVenta nulo id=%s folio=%s",
            venta != null ? venta.getIdVentasDetalle() : null,
            venta != null ? venta.getNumeroTransaccion() : null);
    continue;
}

        BigDecimal totalVenta = venta.getTotalVenta().setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal subtotalVenta = totalVenta.divide(new BigDecimal("1.16"), 2, RoundingMode.HALF_EVEN);
        BigDecimal ivaVenta = totalVenta.subtract(subtotalVenta).setScale(2, RoundingMode.HALF_EVEN);

        totalLote = totalLote.add(totalVenta);
        subtotalLote = subtotalLote.add(subtotalVenta);
        ivaLote = ivaLote.add(ivaVenta);
        procesadas++;
        idsAfectadosOperacionDiaria.add(venta.getIdVentasDetalle());

       }
       LOG.infof("Lote polizas finalizado procesadas=%d subtotal=%s iva=%s total=%s",
            procesadas, subtotalLote, ivaLote, totalLote);

        response.setNumeroTransaccion(this.lotePendientesVentasSucursal());
        response.setSubTotal(subtotalLote);
        response.setTotal(totalLote);
        response.setNumeroArticulos(procesadas);
        this.cambiarEstatusVentasSucursalDetalle(idsAfectadosOperacionDiaria);
        return response;

        
        
    }


    public void cambiarEstatusVentasSucursalDetalle(List<Long> ids){
        this.ventasRepo.changeStatusVentaDetalleSucursal(ids,EstatusVentaEnum.REGISTRADA_ERP);

    }



    public String lotePendientesVentasSucursal(){
        String traceId=UUID.randomUUID().toString().replace("-", "");
        try {
            LOG.info(traceId);


        }catch(Exception e){

            LOG.error(e);
        }
        return traceId;

    }
    
    
}
