package com.ingesis.api_facturas.factura.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class FacturaResponse
{
    private Long id;
    private String nit;
    private String nombre;
    private LocalDate fecha;
    private String  Correlativo;
    private List<FacturaDetalleDto> detalles;
    private BigDecimal total;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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
        return Correlativo;
    }

    public void setCorrelativo(String correlativo) {
        Correlativo = correlativo;
    }

    public List<FacturaDetalleDto> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<FacturaDetalleDto> detalles) {
        this.detalles = detalles;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}
