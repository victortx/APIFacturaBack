package com.ingesis.api_facturas.factura.dto;

import java.math.BigDecimal;

public class FacturaDetalleDto {

    private Long id;
    private String producto;
    private Integer cantidad;
    private BigDecimal lineaTotal;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getLineaTotal() {
        return lineaTotal;
    }

    public void setLineaTotal(BigDecimal lineaTotal) {
        this.lineaTotal = lineaTotal;
    }
}
