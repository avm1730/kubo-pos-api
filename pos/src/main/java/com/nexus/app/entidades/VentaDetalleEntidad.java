package com.nexus.app.entidades;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.nexus.app.entidades.data.EstatusVentaEnum;
import com.nexus.app.entidades.data.TipoVentaEnum;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
@Entity 
@Table (
	name = "ventas_detalle"
)
public class VentaDetalleEntidad {

    @Id
	@Column(name = "id_ventas_detalle")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idVentasDetalle;

	@Column(name = "sucursal_origen", nullable = false, length = 50)
	private String sucursalOrigen;

	@Column(name = "numero_transaccion", nullable = false, unique = true, length = 64)
	private String numeroTransaccion;

	@Column(name = "cantidad_producto_vendido", nullable = false)
	private int cantidadProductoVendido;

	@Column(name = "total_venta", precision = 12, scale = 2, nullable = false)
	private BigDecimal totalVenta = BigDecimal.ZERO;

	@Enumerated(EnumType.STRING)
	@Column(name = "tipo_venta", nullable = false, length = 30)
	private TipoVentaEnum tipoVenta;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "fecha_venta", nullable = false)
	private Date fechaVenta;

	@Column(name = "estatus_venta", nullable = false, length = 30)
	private EstatusVentaEnum estatusVentaEnum = EstatusVentaEnum.PENDIENTE;

	@OneToMany(mappedBy = "ventaDetalle", orphanRemoval = true, cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<VentasEntidad> ventas = new ArrayList<>();

    
    	public void agregarVenta(VentasEntidad venta) {
		if (venta == null) {
			throw new IllegalArgumentException("El renglón de venta no puede ser nulo");
		}
		if (this.ventas == null) {
			this.ventas = new ArrayList<>();
		}
		this.ventas.add(venta);
		venta.setVentaDetalle(this);
	}

	public void removerVenta(VentasEntidad venta) {
		if (venta != null && this.ventas != null) {
			this.ventas.remove(venta);
			venta.setVentaDetalle(null);
		}
	}

	public Long getIdVentasDetalle() {
		return idVentasDetalle;
	}

	public void setIdVentasDetalle(Long idVentasDetalle) {
		this.idVentasDetalle = idVentasDetalle;
	}

	public void setSucursalOrigen(String sucursalOrigen) {
		this.sucursalOrigen = sucursalOrigen;
	}

	public String getSucursalOrigen() {
		return this.sucursalOrigen;
	}

	public String getNumeroTransaccion() {
		return numeroTransaccion;
	}

	public void setNumeroTransaccion(String numeroTransaccion) {
		this.numeroTransaccion = numeroTransaccion;
	}

	public int getCantidadProductoVendido() {
		return cantidadProductoVendido;
	}

	public void setCantidadProductoVendido(int cantidadProductoVendido) {
		this.cantidadProductoVendido = cantidadProductoVendido;
	}

	public BigDecimal getTotalVenta() {
		return totalVenta;
	}

	public void setTotalVenta(BigDecimal totalVenta) {
		this.totalVenta = totalVenta;
	}

	public TipoVentaEnum getTipoVenta() {
		return tipoVenta;
	}

	public void setTipoVenta(TipoVentaEnum tipoVenta) {
		this.tipoVenta = tipoVenta;
	}

	public Date getFechaVenta() {
		return fechaVenta;
	}

	public void setFechaVenta(Date fechaVenta) {
		this.fechaVenta = fechaVenta;
	}

	public List<VentasEntidad> getVentas() {
		return ventas;
	}

	public void setVentas(List<VentasEntidad> ventas) {
		if (this.ventas == null) {
			this.ventas = new ArrayList<>();
		}
		this.ventas.clear();
		if (ventas != null) {
			for (VentasEntidad venta : ventas) {
				agregarVenta(venta);
			}
		}
	}

	public void setEstatusVenta(EstatusVentaEnum estatusVentaEnum) {
		this.estatusVentaEnum = estatusVentaEnum;
	}

	public void setEstatusVentaEnum(EstatusVentaEnum estatusVentaEnum) {
		this.estatusVentaEnum = estatusVentaEnum;
	}

	public EstatusVentaEnum getEstatusVentaEnum() {
		return this.estatusVentaEnum;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		VentaDetalleEntidad that = (VentaDetalleEntidad) o;
		return idVentasDetalle != null && Objects.equals(idVentasDetalle, that.idVentasDetalle);
	}

	@Override
	public int hashCode() {
		return getClass().hashCode();
	}

	@Override
	public String toString() {
		return "VentaDetalleEntidad{" +
				"idVentasDetalle=" + idVentasDetalle +
				", sucursalOrigen='" + sucursalOrigen + '\'' +
				", numeroTransaccion='" + numeroTransaccion + '\'' +
				", totalVenta=" + totalVenta +
				", estatusVentaEnum=" + estatusVentaEnum +
				'}';
	}
}
