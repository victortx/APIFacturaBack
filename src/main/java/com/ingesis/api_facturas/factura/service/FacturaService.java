package com.ingesis.api_facturas.factura.service;


import com.ingesis.api_facturas.factura.dto.*;
import com.ingesis.api_facturas.factura.model.Factura;
import com.ingesis.api_facturas.factura.model.FacturaDetalle;
import com.ingesis.api_facturas.factura.repository.FacturaDetalleRepository;
import com.ingesis.api_facturas.factura.repository.FacturaRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FacturaService {

    private final FacturaRepository facturaRepository;
    private final FacturaDetalleRepository facturaDetalleRepository;

    public FacturaService(FacturaRepository facturaRepository, FacturaDetalleRepository facturaDetalleRepository) {
        this.facturaRepository = facturaRepository;
        this.facturaDetalleRepository = facturaDetalleRepository;
    }

    @Transactional
    public FacturaResponse crearFactura(FacturaCreateRequest request) {
        Factura factura = new Factura();
        factura.setNit(request.getNit());
        factura.setFecha(request.getFecha());
        factura.setCorrelativo(request.getCorrelativo());
        factura.setNombre(request.getNombre());

        if(request.getDetalles() != null) {
            for(FacturaDetalleCreateRequest detalleRequest : request.getDetalles()) {
                FacturaDetalle detalle = new FacturaDetalle();
                detalle.setFactura(factura);
                detalle.setProducto(detalleRequest.getProducto());
                detalle.setCantidad(detalleRequest.getCantidad());
                detalle.setLineaTotal(detalleRequest.getLineaTotal());
                factura.getDetalles().add(detalle);
            }
        }

        Factura guardar = facturaRepository.save(factura);
        return toResponse(guardar);
    }

    @Transactional
    public FacturaResponse actualizarFactura(Long id, FacturaCreateRequest request)
    {
        Factura factura = facturaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe la factura con id " + id));

        factura.setNit(request.getNit());
        factura.setNombre(request.getNombre());
        factura.setFecha(request.getFecha());
        factura.setCorrelativo(request.getCorrelativo());
        factura.getDetalles().clear();

        if (request.getDetalles() != null) {
            for (FacturaDetalleCreateRequest detReq : request.getDetalles()) {
                FacturaDetalle det = new FacturaDetalle();
                det.setFactura(factura);
                det.setProducto(detReq.getProducto());
                det.setCantidad(detReq.getCantidad());
                det.setLineaTotal(detReq.getLineaTotal());
                factura.getDetalles().add(det);
            }
        }
        Factura guardada = facturaRepository.save(factura);
        return toResponse(guardada);
    }

    @Transactional
    public void eliminarDetalle(Long detalleId){
        facturaDetalleRepository.deleteById(detalleId);
    }

    @Transactional(readOnly = true)
    public FacturaResponse getFacturaById(Long id){
        Factura factura = facturaRepository.findById(id).orElseThrow(() -> new RuntimeException("No existe la factura"));
        return toResponse(factura);
    }

    @Transactional
    public void eliminarFactura(Long id){
        facturaRepository.deleteById(id);
    }

    @Transactional
    public FacturaDetalleDto addDetalle(Long id, FacturaDetalleCreateRequest facturaDetalleCreateRequest){
        Factura  factura = facturaRepository.findById(id).orElseThrow(() -> new RuntimeException("Factura no encontrada"));
        FacturaDetalle facturaDetalle = new FacturaDetalle();
        facturaDetalle.setFactura(factura);
        facturaDetalle.setProducto(facturaDetalleCreateRequest.getProducto());
        facturaDetalle.setCantidad(facturaDetalleCreateRequest.getCantidad());
        facturaDetalle.setLineaTotal(facturaDetalleCreateRequest.getLineaTotal());
        FacturaDetalle guardar = facturaDetalleRepository.save(facturaDetalle);
        return toDetalleDto(guardar);
    }

    @Transactional(readOnly = true)
    public List<FacturaResumenDto> getTodoFacturasTotal() {
        return facturaRepository.findAllFacturaResumenDto();
    }



    // Se crea un Mappers para la respuesta
    private FacturaResponse toResponse(Factura factura) {
        FacturaResponse facturaResponse = new FacturaResponse();
        facturaResponse.setId(factura.getId());
        facturaResponse.setNit(factura.getNit());
        facturaResponse.setFecha(factura.getFecha());
        facturaResponse.setCorrelativo(factura.getCorrelativo());
        facturaResponse.setNombre(factura.getNombre());
        facturaResponse.setDetalles(factura.getDetalles().stream()
                .map(this::toDetalleDto)
                .collect(Collectors.toList()));
        facturaResponse.setTotal(factura.getTotal());
        return facturaResponse;
    }

    private FacturaDetalleDto toDetalleDto(FacturaDetalle facturaDetalle) {
        FacturaDetalleDto facturaDetalleDto = new FacturaDetalleDto();
        facturaDetalleDto.setId(facturaDetalle.getId());
        facturaDetalleDto.setCantidad(facturaDetalle.getCantidad());
        facturaDetalleDto.setLineaTotal(facturaDetalle.getLineaTotal());
        facturaDetalleDto.setProducto(facturaDetalle.getProducto());
        return facturaDetalleDto;
    }
}
