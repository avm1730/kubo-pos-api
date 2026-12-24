package com.nexus.app.servicio;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.jboss.logging.Logger;

import com.nexus.app.entidades.ProductoEntidad;
import com.nexus.app.entidades.VentaDetalleEntidad;
import com.nexus.app.entidades.VentasEntidad;
import com.nexus.app.entidades.data.EstatusVentaEnum;
import com.nexus.app.entidades.data.TipoVentaEnum;
import com.nexus.app.repository.VentasDetalleRepository;
import com.nexus.app.servicio.dto.MovimientoContableDto;
import com.nexus.app.servicio.dto.PolizaSucursalData;
import com.nexus.app.servicio.dto.ProductoDto;
import com.nexus.app.servicio.dto.VentaDto;
import com.nexus.app.servicio.dto.VentasSucursalResponse;
import com.nexus.app.servicio.dto.LoteVentasErpRequest.DestinoLoteEnum;
import com.nexus.app.transaccional.ProductoTransactional;
import com.nexus.app.transaccional.VentasTransactional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
@ApplicationScoped 
public class VentasServicio {

    private VentaDetalleEntidad ventaEntidadDetalleEntidad;
    private List<VentaDetalleEntidad> ventaEntidadDetalleList;

	
    @Inject 
    VentasDetalleRepository ventasDetalleRepository;
	@Inject 
	VentasTransactional ventasTransaction;
	
	@Inject
	ProductoTransactional productoTransactional;

    @Inject 
    NumeroTransaccion numeroTransaccion;
    
    @Inject 
    GeneradorLotesCodigo generadorLotesCodigo;

    private BigDecimal montoTotalTransaccion;
    private int totalElementosTransaccion;
    private List<String>transacciones;
    private List<ProductoDto> productos;

    private List<VentaDetalleEntidad> ventasDetalles;


	/*
	 * DESCRIPCION CLASE: 
	 * Encargada de Agregar la venta a la base de datos para registrar los movimientos de las sucursales. .....
	 * NumeroCambio: 00000000
	 * Version: MVP 0.0.0
	 * Autor: Arturo Vazquez
	 * **/
	
	private static final BigDecimal TASA_IVA=new BigDecimal("1.16");
	private static final BigDecimal IVA=new BigDecimal("0.16");
    private static final Logger LOG = Logger.getLogger(VentasServicio.class);
    
    public VentasSucursalResponse guardarVenta(VentaDto venta) {
        try{

        }catch(Exception e){
            LOG.error(e);

        }
        if (venta == null || venta.getProducto() == null || venta.getProducto().isEmpty()) {
            LOG.error("NO SE ENCUENTRA UN ELEMENNTO EN LA LISTA");

            return null;
        }

    String transaccion=numeroTransaccion.generarNumeroTransaccionSinGuiones(null, null, null);
    LOG.infof("Iniciando guardarVenta folio=%s renglonesRequest=%d", transaccion, venta.getProducto().size());
    VentaDetalleEntidad ventaDetalle = new VentaDetalleEntidad();
    ventaDetalle.setNumeroTransaccion(transaccion);
    ventaDetalle.setTipoVenta(TipoVentaEnum.TARJETA_CREDITO);
    ventaDetalle.setFechaVenta(new Date(System.currentTimeMillis() ));
    ventaDetalle.setSucursalOrigen("MATRIZ");
    ventaDetalle.setEstatusVenta(EstatusVentaEnum.PENDIENTE);

    int totalElementosVenta=0;
        List<VentasEntidad> renglones = new ArrayList<>();
        BigDecimal montoTotal=new BigDecimal("0");
        for (ProductoDto p : venta.getProducto()) {
            VentasEntidad ventasEntidad = new VentasEntidad();
            ventasEntidad.setCodigoProducto(p.getCodigoBarraProducto());
            ventasEntidad.setDescripcionProducto(p.getDescripcionProducto());
            
            

            BigDecimal cantidad = p.getCantidadProducto() == 0
                    ? BigDecimal.ONE
                    : BigDecimal.valueOf(p.getCantidadProducto());
                    totalElementosVenta=totalElementosVenta+p.getCantidadProducto();
            BigDecimal monto = p.getTotal() == null ? BigDecimal.ZERO : p.getTotal();
            ventasEntidad.setCantidadProducto(p.getCantidadProducto());

            BigDecimal total = cantidad.multiply(monto).setScale(2, RoundingMode.HALF_EVEN);
            montoTotal=montoTotal.add(total);
            ventasEntidad.setTotal(total);
            ventasEntidad.setVentaDetalle(ventaDetalle); 
            renglones.add(ventasEntidad);
        }
        ventaDetalle.setCantidadProductoVendido(totalElementosVenta);
        ventaDetalle.setTotalVenta(this.totalVenta(montoTotal));

        ventaDetalle.setVentas(renglones);
        this.ventasTransaction.guardarVenta(ventaDetalle);
        VentasSucursalResponse response=new VentasSucursalResponse();
    response.setNumeroTransaccion(transaccion);
    response.setNumeroArticulos(totalElementosVenta);
    response.setSubTotal(this.subTotal(montoTotal));
    response.setTotal(montoTotal);

    return response;
    }



    
    
    
    public ProductoDto buscarProducto(String codigoProducto, int cantidadProducto) {
        ProductoDto response = new ProductoDto();
        if (cantidadProducto <= 0) {
            return response;
        }

        Optional<ProductoEntidad> producto = this.productoTransactional.obtenerProductoPorCodigo(codigoProducto);
        if (producto.isPresent()) {
            ProductoEntidad p = producto.get();

            BigDecimal precioUnitario = (p.getPrecioVenta() != null)
                    ? p.getPrecioVenta().setScale(2, RoundingMode.HALF_EVEN)
                    : BigDecimal.ZERO;

            BigDecimal totalRenglon = precioUnitario
                    .multiply(BigDecimal.valueOf(cantidadProducto))
                    .setScale(2, RoundingMode.HALF_EVEN);

            response.setCodigoBarraProducto(p.getCodigoBarra());
            response.setDescripcionProducto(p.getDescripcionProducto());
            response.setPrecioProducto(precioUnitario);
            response.setCantidadProducto(cantidadProducto);
            response.setTotal(totalRenglon);
        }

        return response;
        
    }

    public BigDecimal subTotal(BigDecimal subtotal){

        return subtotal.divide(TASA_IVA, 2, RoundingMode.HALF_EVEN);

    }

    public BigDecimal totalVenta(BigDecimal montoTotal){
        montoTotal=montoTotal.multiply(TASA_IVA);
        return montoTotal;
    }


    public List<VentaDetalleEntidad> getConcentradoVentasDiarias()
    {
      List<VentaDetalleEntidad> pendientes = this.ventasTransaction
            .agruparPorEstatusSucursalYCodigo(EstatusVentaEnum.PENDIENTE);
    return pendientes != null ? pendientes : List.of();
    }


    /// CONTABILIDAD OCUPO MONTO Y TOTAL DE ELMENTOS Y PARA LOGISTICA TAMBIEN ENTOONCES LO HAGO EN UNA Y DESPEUES LO PASO 
    public BigDecimal getMontoTransaccion(){

        this.montoTotalTransaccion=this.ventasDetalles.stream()
                .map(VentaDetalleEntidad::getTotalVenta)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return this.montoTotalTransaccion;
    }


    public int getTotalElementosVenta(List<VentaDetalleEntidad> ventas) {
        if (ventas == null || ventas.isEmpty()) {
            return 0;
        }
        return ventas.stream()
                .mapToInt(VentaDetalleEntidad::getCantidadProductoVendido)
                .sum();
    }
    
    public MovimientoContableDto armarLoteContabilidad(){
        PolizaSucursalData daoPolizaSucursalData=this.ventaPolizaDetalles();



        // Lógica para armar el lote de contabilidad
       MovimientoContableDto movimientoContableDto=new MovimientoContableDto();
       movimientoContableDto.setIdLote(this.generadorLotesCodigo.generarCodigoLote());
       movimientoContableDto.setTraceId(this.generadorLotesCodigo.generarTrazaLote());
       movimientoContableDto.setOrigen("POS");
       movimientoContableDto.setDestino(DestinoLoteEnum.CONTABILIDAD);
       //DAtA
       movimientoContableDto.setListaFolios(daoPolizaSucursalData.getListaFolios());
       movimientoContableDto.setTotalElementos(daoPolizaSucursalData.getTotalElementos());
       movimientoContableDto.setMontoPoliza(daoPolizaSucursalData.getTotalMonto());
       movimientoContableDto.setTipoPoliza(MovimientoContableDto.TipoPolizaEnum.POLIZA_VENTA_SUCURSAL);
       movimientoContableDto.setFecha(new Date(System.currentTimeMillis()));
       return movimientoContableDto;

       
      
       // Aquí puedes agregar la lógica para llenar los folios en la listaFolios

       // Finalmente, envía el movimientoContableDto a donde necesites
   }

        int totalElementos;
        List<Long> listaFolios;
        Date fecha;

         public PolizaSucursalData ventaPolizaDetalles(){
            int totaleElmentos=0;
            BigDecimal montoTotal=BigDecimal.ZERO;
            List<String> listaFolios = new ArrayList<String>();
       ventaEntidadDetalleList= this.ventasDetalleRepository.agruparPorEstatusSucursalYCodigo(EstatusVentaEnum.PENDIENTE);
       for (VentaDetalleEntidad detalle : ventaEntidadDetalleList) {
        listaFolios.add(detalle.getNumeroTransaccion());

           // Lógica para procesar cada detalle de ventafo
           for(VentasEntidad ventas: detalle.getVentas()) {
            totaleElmentos=totaleElmentos+ventas.getCantidadProducto();
            montoTotal=montoTotal.add(ventas.getTotal());


               // Procesar cada venta
           }


       }
       PolizaSucursalData polizaData = new PolizaSucursalData();
       polizaData.setListaFolios(listaFolios);
       polizaData.setTotalElementos(totaleElmentos);
       polizaData.setTotalMonto(montoTotal);
       return polizaData;

    }

    
}
