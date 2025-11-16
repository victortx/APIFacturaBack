package com.ingesis.api_facturas.factura.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class FacturaResumenDto {
    private Long id;
    private String nit;
    private String nombre;
    private LocalDate fecha;
    private String correlativo;
    private BigDecimal total;

    public FacturaResumenDto(Long id, String nit, String nombre, LocalDate fecha, String correlativo, BigDecimal total) {
        this.id = id;
        this.nit = nit;
        this.nombre = nombre;
        this.fecha = fecha;
        this.correlativo = correlativo;
        this.total = total;
    }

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
        return correlativo;
    }

    public void setCorrelativo(String correlativo) {
        this.correlativo = correlativo;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}
