package com.ingesis.api_facturas.factura.dto;

import java.math.BigDecimal;

public class FacturaDetalleCreateRequest {
    private String producto;
    private Integer cantidad;
    private BigDecimal lineaTotal;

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
