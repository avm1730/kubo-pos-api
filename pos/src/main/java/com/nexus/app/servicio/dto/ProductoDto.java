package com.nexus.app.servicio.dto;

import java.math.BigDecimal;

public class ProductoDto {

    private String codigoBarraProducto;
	    private   String descripcionProducto;
	    private BigDecimal precioProducto;
	    private int cantidadProducto;
	    private  BigDecimal total;
		public String getCodigoBarraProducto() {
			return codigoBarraProducto;
		}
		public void setCodigoBarraProducto(String codigoBarraProducto) {
			this.codigoBarraProducto = codigoBarraProducto;
		}
		public String getDescripcionProducto() {
			return descripcionProducto;
		}
		public void setDescripcionProducto(String descripcionProducto) {
			this.descripcionProducto = descripcionProducto;
		}
		public BigDecimal getPrecioProducto() {
			return precioProducto;
		}
		public void setPrecioProducto(BigDecimal precioProducto) {
			this.precioProducto = precioProducto;
		}
		public int getCantidadProducto() {
			return cantidadProducto;
		}
		public void setCantidadProducto(int cantidadProducto) {
			this.cantidadProducto = cantidadProducto;
		}
		public BigDecimal getTotal() {
			return total;
		}
		public void setTotal(BigDecimal total) {
			this.total = total;
		}
	    
    
}
