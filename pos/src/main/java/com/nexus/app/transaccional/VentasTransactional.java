package com.nexus.app.transaccional;

import java.util.List;

import com.nexus.app.entidades.VentaDetalleEntidad;
import com.nexus.app.entidades.data.EstatusVentaEnum;
import com.nexus.app.repository.VentasDetalleRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
@ApplicationScoped 
public class VentasTransactional {

    @Inject 
	VentasDetalleRepository ventasDetalle;
	
	@Transactional
	public void guardarVenta(VentaDetalleEntidad entidad) {
		
		this.ventasDetalle.save(entidad);
		
	}

	@Transactional 
	public void updateEstatusVentaSucursalDetalle(List<Long> ids){
		this.ventasDetalle.changeStatusVentaDetalleSucursal(ids,EstatusVentaEnum.REGISTRADA_ERP);
	}

	@Transactional 
	public List<VentaDetalleEntidad> agruparPorEstatusSucursalYCodigo(EstatusVentaEnum estatus){
		return this.ventasDetalle.agruparPorEstatusSucursalYCodigo(estatus);
	}
    
}
