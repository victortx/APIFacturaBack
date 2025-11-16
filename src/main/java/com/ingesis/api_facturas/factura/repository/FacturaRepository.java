package com.ingesis.api_facturas.factura.repository;

import com.ingesis.api_facturas.factura.dto.FacturaResumenDto;
import com.ingesis.api_facturas.factura.model.Factura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FacturaRepository extends JpaRepository<Factura, Long> {

    @Query("""
            SELECT NEW com.ingesis.api_facturas.factura.dto.FacturaResumenDto(
                i.id, i.nit, i.nombre, i.fecha, i.correlativo,
                COALESCE(SUM(d.lineaTotal), 0)
            )
            FROM Factura i
            LEFT JOIN i.detalles d
            GROUP BY i.id, i.nit, i.nombre, i.fecha, i.correlativo
            ORDER BY i.fecha DESC, i.id DESC
            """)
    List<FacturaResumenDto> findAllFacturaResumenDto();
}
