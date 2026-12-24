package com.nexus.app.servicio.dto;

import java.math.BigDecimal;

public class MovimientoContableDto  extends LoteVentasErpRequest {
      public enum TipoPolizaEnum {
                POLIZA_VENTA_SUCURSAL
        }

        private String polizaId;
        private TipoPolizaEnum tipoPoliza;
        private BigDecimal montoPoliza;
        private int totalElementos;

        public String getPolizaId() {
                return polizaId;
        }

        public TipoPolizaEnum getTipoPoliza() {
                return tipoPoliza;
        }
        public void setTipoPoliza(TipoPolizaEnum tipoPoliza) {
                this.tipoPoliza = tipoPoliza;
        }

        public BigDecimal getMontoPoliza() {
                return montoPoliza;
        }
        public void setMontoPoliza(BigDecimal montoPoliza) {
                this.montoPoliza = montoPoliza;
        }

        public int getTotalElementos() {
                return totalElementos;
        }

        public void setTotalElementos(int totalElementos) {
                this.totalElementos = totalElementos;
        }

}
