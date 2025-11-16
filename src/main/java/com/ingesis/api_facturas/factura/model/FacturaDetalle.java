package com.ingesis.api_facturas.factura.model;


import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "factura_detalle")
public class FacturaDetalle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "factura_id", nullable = false)
    private Factura factura;

    @Column(nullable = false)
    private String producto;

    @Column(nullable = false)
    private Integer Cantidad;

    @Column(nullable = false)
    private BigDecimal lineaTotal;

    public FacturaDetalle() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Factura getFactura() {
        return factura;
    }

    public void setFactura(Factura factura) {
        this.factura = factura;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public Integer getCantidad() {
        return Cantidad;
    }

    public void setCantidad(Integer cantidad) {
        Cantidad = cantidad;
    }

    public BigDecimal getLineaTotal() {
        return lineaTotal;
    }

    public void setLineaTotal(BigDecimal lineaTotal) {
        this.lineaTotal = lineaTotal;
    }
}
