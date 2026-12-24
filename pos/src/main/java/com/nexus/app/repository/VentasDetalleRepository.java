package com.nexus.app.repository;
import java.util.List;

import com.nexus.app.entidades.VentaDetalleEntidad;
import com.nexus.app.entidades.data.EstatusVentaEnum;
import com.nexus.core.repository.Repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class VentasDetalleRepository extends NexusCrud<VentaDetalleEntidad> {

    public VentasDetalleRepository() {
        super(VentaDetalleEntidad.class);
    }

    public List<VentaDetalleEntidad> buscarPorEstatus(EstatusVentaEnum estatus) {
    return em.createQuery(
                    "SELECT v FROM VentaDetalleEntidad v WHERE v.estatusVentaEnum = :estatus ORDER BY v.fechaVenta ASC, v.idVentasDetalle ASC",
                    VentaDetalleEntidad.class)
            .setParameter("estatus", estatus)
            .getResultList();
}
	public List<VentaDetalleEntidad> buscarPendientes(){
		return this.buscarPorEstatus(EstatusVentaEnum.PENDIENTE);
	}

	@Transactional 
	public int changeStatusVentaDetalleSucursal(List<Long> ids,EstatusVentaEnum nuevoEstatus ){

		return em.createQuery(
                    "UPDATE VentaDetalleEntidad v SET v.estatusVentaEnum = :estatus WHERE v.idVentasDetalle IN :ids")
            .setParameter("estatus", nuevoEstatus)
            .setParameter("ids", ids)
            .executeUpdate();

	}

	public List<VentaDetalleEntidad> agruparPorEstatusSucursalYCodigo(EstatusVentaEnum estatus){

	return em.createQuery(
                """
                SELECT DISTINCT v
                FROM VentaDetalleEntidad v
                LEFT JOIN FETCH v.ventas d
                WHERE v.estatusVentaEnum = :estatus
                AND v.totalVenta IS NOT NULL
                ORDER BY v.fechaVenta ASC, v.idVentasDetalle ASC
                """,
                VentaDetalleEntidad.class)
        .setParameter("estatus", estatus)
        .setMaxResults(500)
        .getResultList();
	}

}
