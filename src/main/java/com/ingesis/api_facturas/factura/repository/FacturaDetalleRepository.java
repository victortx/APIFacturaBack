package com.ingesis.api_facturas.factura.repository;

import com.ingesis.api_facturas.factura.model.FacturaDetalle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacturaDetalleRepository extends JpaRepository<FacturaDetalle, Long> {
}
