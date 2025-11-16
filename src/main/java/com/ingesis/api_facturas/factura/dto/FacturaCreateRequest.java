package com.ingesis.api_facturas.factura.dto;

import java.time.LocalDate;
import java.util.List;

public class FacturaCreateRequest {
    private String nit;
    private String nombre;
    private LocalDate fecha;
    private String correlativo;
    private List<FacturaDetalleCreateRequest> detalles;

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getCorrelativo() {
        return correlativo;
    }

    public void setCorrelativo(String correlativo) {
        this.correlativo = correlativo;
    }

    public List<FacturaDetalleCreateRequest> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<FacturaDetalleCreateRequest> detalles) {
        this.detalles = detalles;
    }
}
