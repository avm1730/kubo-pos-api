package com.nexus.app.servicio.dto;

import java.math.BigDecimal;

public class VentasSucursalResponse {
    
    private String numeroTransaccion;
    private int numeroArticulos;
    private BigDecimal subTotal;
    private BigDecimal total;

    public void setNumeroTransaccion(String numeroTransaccion){
        this.numeroTransaccion=numeroTransaccion;
    }

    public String getNumeroTransaccion(){
        return this.numeroTransaccion;

    }

    public void setNumeroArticulos(int numeroArticulos){
        this.numeroArticulos=numeroArticulos;
    }

    public int getNumeroArticulos(){
        return this.numeroArticulos;
    }

    public void setSubTotal(BigDecimal subTotal){
        this.subTotal=subTotal;
    }

    public BigDecimal getSubtotal(){
        return this.subTotal;
    }

    public void setTotal(BigDecimal total){
        this.total=total;
    }

    public BigDecimal getTotal(){
        return this.total;
    }

}
