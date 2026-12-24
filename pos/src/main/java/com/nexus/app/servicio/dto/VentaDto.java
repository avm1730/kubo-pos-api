package com.nexus.app.servicio.dto;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

import com.nexus.app.entidades.data.TipoVentaEnum;

public class VentaDto {
    
    private String numeroTransaccion;
	private TipoVentaEnum tipoVentaEnum;
	private String sucursal;
	private Date fechaVenta;
	private BigDecimal subTotalVenta;
	private BigDecimal iva;
	private BigDecimal total;
	private List<ProductoDto> producto;
	
	public String getNumeroTransaccion() {
		return numeroTransaccion;
	}
	public void setNumeroTransaccion(String numeroTransaccion) {
		this.numeroTransaccion = numeroTransaccion;
	}
	
	public TipoVentaEnum getTipoVentaEnum() {
		return tipoVentaEnum;
	}
	public void setTipoVentaEnum(TipoVentaEnum tipoVentaEnum) {
		this.tipoVentaEnum = tipoVentaEnum;
	}
	public String getSucursal() {
		return sucursal;
	}
	public void setSucursal(String sucursal) {
		this.sucursal = sucursal;
	}
	public List<ProductoDto> getProducto() {
		return producto;
	}
	public void setProducto(List<ProductoDto> producto) {
		this.producto = producto;
	}
	public Date getFechaVenta() {
		return fechaVenta;
	}
	public void setFechaVenta(Date fechaVenta) {
		this.fechaVenta = fechaVenta;
	}
	
}
