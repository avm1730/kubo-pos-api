package com.nexus.app.servicio.dto;

import java.math.BigDecimal;
import java.util.List;

public class PolizaSucursalData {


    private List<String> listaFolios;
    private int totalElementos;
    private BigDecimal totalMonto;

    public BigDecimal getTotalMonto() {
        return totalMonto;
    }

    public void setTotalMonto(BigDecimal totalMonto) {
        this.totalMonto = totalMonto;
    }

    public int getTotalElementos() {
        return totalElementos;
    }

    public void setTotalElementos(int totalElementos) {
        this.totalElementos = totalElementos;
    }

    public List<String> getListaFolios() {
        return listaFolios;
    }

    public void setListaFolios(List<String> listaFolios) {
        this.listaFolios = listaFolios;
    }
    
}
