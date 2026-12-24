package com.nexus.app.entidades;

import java.math.BigDecimal;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity 
@Table(name="inventario_sucursal")
public class ProductoEntidad {
    	@Id
	@Column(name = "id_producto_sucursal")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idProductoSucursal;

	@Column(name = "codigo_barras", nullable = false, unique = true, length = 64)
	private String codigoBarra;

	@Column(name = "descripcion_producto", nullable = false, length = 255)
	private String descripcionProducto;

	@Column(name = "existencia_producto", nullable = false)
	private int existencia;

	@Column(name = "precio_venta", precision = 12, scale = 2, nullable = false)
	private BigDecimal precioVenta = BigDecimal.ZERO;

	public Long getIdProductoSucursal() {
		return idProductoSucursal;
	}

	public void setIdProductoSucursal(Long idProductoSucursal) {
		this.idProductoSucursal = idProductoSucursal;
	}

	public String getCodigoBarra() {
		return codigoBarra;
	}

	public void setCodigoBarra(String codigoBarra) {
		this.codigoBarra = codigoBarra;
	}

	public String getDescripcionProducto() {
		return descripcionProducto;
	}

	public void setDescripcionProducto(String descripcionProducto) {
		this.descripcionProducto = descripcionProducto;
	}

	public int getExistencia() {
		return existencia;
	}

	public void setExistencia(int existencia) {
		this.existencia = existencia;
	}

	public BigDecimal getPrecioVenta() {
		return precioVenta;
	}

	public void setPrecioVenta(BigDecimal precioVenta) {
		this.precioVenta = precioVenta;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		ProductoEntidad that = (ProductoEntidad) o;
		return idProductoSucursal != null && Objects.equals(idProductoSucursal, that.idProductoSucursal);
	}

	@Override
	public int hashCode() {
		return getClass().hashCode();
	}

	@Override
	public String toString() {
		return "ProductoEntidad{" +
				"idProductoSucursal=" + idProductoSucursal +
				", codigoBarra='" + codigoBarra + '\'' +
				", descripcionProducto='" + descripcionProducto + '\'' +
				", existencia=" + existencia +
				", precioVenta=" + precioVenta +
				'}';
	}
}
