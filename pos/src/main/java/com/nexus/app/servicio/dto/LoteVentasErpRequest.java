package com.nexus.app.servicio.dto;

import java.sql.Date;
import java.util.List;

public class LoteVentasErpRequest {

    public enum DestinoLoteEnum {
        CONTABILIDAD,
        LOGISTICA
        }

        String idLote;
        String traceId;
        String origen;
        DestinoLoteEnum destino;
        int totalElementos;
        List<String> listaFolios;
        Date fecha;

        public String getIdLote() {
                return idLote;
        }
        public void setIdLote(String idLote) {
                this.idLote = idLote;
        }

        public String getTraceId() {
                return traceId;
        }
        public void setTraceId(String traceId) {
                this.traceId = traceId;
        }


        public String getOrigen() {
                return origen;
        }
        public void setOrigen(String origen) {
                this.origen = origen;
        }
        public DestinoLoteEnum getDestino() {
                return destino;
        }
        public void setDestino(DestinoLoteEnum destino) {
                this.destino = destino;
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

        public Date getFecha() {
                return fecha;
        }
        public void setFecha(Date fecha) {
                this.fecha = fecha;
        }
    
}
