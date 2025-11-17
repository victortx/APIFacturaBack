package com.ingesis.api_facturas.factura.controller;

import com.ingesis.api_facturas.factura.dto.*;
import com.ingesis.api_facturas.factura.service.FacturaService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facturas")
@SecurityRequirement(name = "bearerAuth")
public class FacturaController {

    private final FacturaService facturaService;

    public FacturaController(FacturaService facturaService) {
        this.facturaService = facturaService;
    }

    // CREAR FACTURA
    @PostMapping
    public FacturaResponse createFactura(@RequestBody FacturaCreateRequest facturaCreateRequest){
        return this.facturaService.crearFactura(facturaCreateRequest);
    }

    // actualizar la factura
    @PostMapping("/{id}")
    public FacturaResponse updateFactura(@PathVariable Long id,
                                         @RequestBody FacturaCreateRequest facturaUpdateRequest) {
        return facturaService.actualizarFactura(id, facturaUpdateRequest);
    }

    // ELIMINAR FACTURA
    @DeleteMapping("/{id}")
    public void deleteFactura(@PathVariable Long id){
        facturaService.eliminarFactura(id);
    }

    // CREAR un detalle factura para una existente
    @PostMapping("/{facturaId}/detalle")
    public FacturaDetalleDto addDetalle(@PathVariable Long facturaId, @RequestBody FacturaDetalleCreateRequest facturaDetalleCreateRequest){
        return facturaService.addDetalle(facturaId, facturaDetalleCreateRequest);
    }

    // ELIMINAR EL DETALLE DE LA FACTURA
    @DeleteMapping("/detalles/{detalleId}")
    public void deleteDetalle(@PathVariable Long detalleId){
        facturaService.eliminarDetalle(detalleId);
    }

    //OBTENER UNA FACTURA CON SU DETALLE
    @GetMapping("/{id}")
    public FacturaResponse getFacturaId(@PathVariable Long id){
        return facturaService.getFacturaById(id);
    }

    // API para Obtener la lista de facturas con monto
    @GetMapping
    public List<FacturaResumenDto> getFacturas() {
        return this.facturaService.getTodoFacturasTotal();
    }

}
