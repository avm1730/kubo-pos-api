package com.nexus.app.servicio;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

import com.nexus.app.entidades.data.TipoVentaEnum;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.ApplicationPath;

@ApplicationScoped 
public class NumeroTransaccion {

    	private static final ZoneId ZONA_OPERATIVA = ZoneId.of("America/Monterrey");
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("yyyyMMdd");
	
   public String generar(String codigoSucursal, String codigoCaja, Instant instanteVenta) {
        String sucursalLimpia = normalizarSegmento(codigoSucursal, "codigoSucursal");
        String cajaLimpia = normalizarSegmento(codigoCaja, "codigoCaja");
        Instant instante = Objects.requireNonNullElseGet(instanteVenta, Instant::now);

        String fecha = LocalDate.ofInstant(instante, ZONA_OPERATIVA).format(FORMATO_FECHA);

        long millis = instante.toEpochMilli();
        String ultimos3Digitos = String.format("%03d", Math.abs(millis % 1000));

        return sucursalLimpia + cajaLimpia + fecha + ultimos3Digitos;
    }

    private String normalizarSegmento(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El campo '" + campo + "' es obligatorio para generar el número de transacción");
        }
        return valor.trim().toUpperCase().replace("-", "");
    }
    
    
	public String genenearNumeroTransaccion(Long idSucursal,Long idCaja,LocalDateTime fechaOperacion) {
		
		Long sucursal= (idSucursal != null) ? idSucursal :getIdSucursalOrigen();
		Long caja= (idCaja != null) ? idCaja : getIdSucursalOrigen();
		
		LocalDateTime fechaBase =(fechaOperacion !=null ) ? fechaOperacion : LocalDateTime.now();
		String fechaFmt = fechaBase.format(java.time.format.DateTimeFormatter.BASIC_ISO_DATE);
		String ts = String.valueOf(System.currentTimeMillis());
	    String ultimosTresTs = ts.substring(Math.max(0, ts.length() - 3));
	    return String.format
        ("%02d-%02d-%s-%s", 
	    sucursal,
	    caja,
	    fechaFmt,
	    ultimosTresTs);
		
		
	}

    public String generarNumeroTransaccionSinGuiones(Long idSucursal, Long idCaja, LocalDateTime fechaOperacion) {
    Long sucursal = (idSucursal != null) ? idSucursal : getIdSucursalOrigen();
    Long caja = (idCaja != null) ? idCaja : 1L; // o getIdCajaDefault() si tienes uno

    LocalDateTime fechaBase = (fechaOperacion != null) ? fechaOperacion : LocalDateTime.now();
    String fechaFmt = fechaBase.format(java.time.format.DateTimeFormatter.BASIC_ISO_DATE);
    String ts = String.valueOf(System.currentTimeMillis());
    String ultimosTresTs = ts.substring(Math.max(0, ts.length() - 3));

    return String.format("%02d%02d%s%s", sucursal, caja, fechaFmt, ultimosTresTs);
}
	

    public String getSucursalOrigen() {
    	return "MTY_MATRIZ";
    }
    
    public long getIdSucursalOrigen() {
    	long idSucursal=1L;
    	
    	return idSucursal;
    }
    
    
    public long getIdEmpleado() {
    	long idEmpleado=1L;
    	
    	return idEmpleado;
    }
    
    
    public TipoVentaEnum getTipoVenta() {
    	return TipoVentaEnum.CONTADO;
    }
    
    public LocalDateTime getFechaVenta() {
    	return LocalDateTime.now();
    }
 
    
}
