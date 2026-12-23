package com.nexus.app.servicio;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

import jakarta.enterprise.context.ApplicationScoped;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

@ApplicationScoped
public class ReportesServicio {

    private static final String RUTA_REPORTE = "/reportes/prueba.jasper";

    public byte[] generarPdf(Map<String, Object> parametros, List<?> detalles) {
        try (InputStream inputStream = getClass().getResourceAsStream(RUTA_REPORTE)) {
            if (inputStream == null) {
                throw new IllegalArgumentException("No se encontró el reporte en el classpath: " + RUTA_REPORTE);
            }

            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(detalles);
            JasperPrint jasperPrint = JasperFillManager.fillReport(inputStream, parametros, dataSource);

            return JasperExportManager.exportReportToPdf(jasperPrint);
        } catch (JRException e) {
            throw new RuntimeException("Error al generar el reporte PDF", e);
        } catch (Exception e) {
            throw new RuntimeException("Error inesperado al cargar o generar el reporte PDF", e);
        }
    }
}
