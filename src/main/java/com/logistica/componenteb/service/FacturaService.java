package com.logistica.componenteb.service;

import com.logistica.componenteb.dto.EstadisticasFacturasDTO;
import com.logistica.componenteb.dto.FacturaCreateDTO;
import com.logistica.componenteb.dto.FacturaResponseDTO;
import com.logistica.componenteb.entity.Factura;
import com.logistica.componenteb.entity.Factura.EstadoFactura;
import com.logistica.componenteb.entity.Proveedor;
import com.logistica.componenteb.exception.ResourceAlreadyExistsException;
import com.logistica.componenteb.exception.ResourceNotFoundException;
import com.logistica.componenteb.mapper.FacturaMapper;
import com.logistica.componenteb.repository.FacturaRepository;
import com.logistica.componenteb.repository.ProveedorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Servicio para la gestión de facturas
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class FacturaService {

    private final FacturaRepository facturaRepository;
    private final ProveedorRepository proveedorRepository;
    private final FacturaMapper facturaMapper;

    // Inyección opcional del Componente C eliminada para evitar problemas de dependencias

    /**
     * Crea una nueva factura
     */
    public FacturaResponseDTO crearFactura(FacturaCreateDTO facturaCreateDTO) {
        log.info("Creando nueva factura con número: {}", facturaCreateDTO.getNumeroFactura());

        // Verificar que el proveedor existe
        Proveedor proveedor = proveedorRepository.findById(facturaCreateDTO.getProveedorId())
            .orElseThrow(() -> new ResourceNotFoundException(
                "Proveedor no encontrado con ID: " + facturaCreateDTO.getProveedorId()));

        // Verificar que no exista una factura con el mismo número
        if (facturaRepository.existsByNumeroFactura(facturaCreateDTO.getNumeroFactura())) {
            throw new ResourceAlreadyExistsException(
                "Ya existe una factura con número: " + facturaCreateDTO.getNumeroFactura());
        }

        Factura factura = facturaMapper.toEntity(facturaCreateDTO, proveedor);

        // Generar código único si no se proporciona
        if (factura.getNumeroFactura() == null || factura.getNumeroFactura().trim().isEmpty()) {
            String codigoUnico = generarCodigoUnico("FACTURA");
            factura.setNumeroFactura(codigoUnico);
        }

        Factura facturaGuardada = facturaRepository.save(factura);

        log.info("Factura creada exitosamente con ID: {}", facturaGuardada.getId());
        return facturaMapper.toResponseDTO(facturaGuardada);
    }

    /**
     * Obtiene una factura por ID
     */
    @Transactional(readOnly = true)
    public FacturaResponseDTO obtenerFacturaPorId(Long id) {
        log.info("Obteniendo factura con ID: {}", id);

        Factura factura = facturaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Factura no encontrada con ID: " + id));

        return facturaMapper.toResponseDTO(factura);
    }

    /**
     * Obtiene todas las facturas con paginación
     */
    @Transactional(readOnly = true)
    public Page<FacturaResponseDTO> obtenerTodasLasFacturas(Pageable pageable) {
        log.info("Obteniendo facturas con paginación: {}", pageable);

        Page<Factura> facturas = facturaRepository.findAll(pageable);
        return facturas.map(facturaMapper::toResponseDTO);
    }

    /**
     * Obtiene facturas por proveedor
     */
    @Transactional(readOnly = true)
    public Page<FacturaResponseDTO> obtenerFacturasPorProveedor(Long proveedorId, Pageable pageable) {
        log.info("Obteniendo facturas del proveedor: {}", proveedorId);

        // Verificar que el proveedor existe
        if (!proveedorRepository.existsById(proveedorId)) {
            throw new ResourceNotFoundException("Proveedor no encontrado con ID: " + proveedorId);
        }

        Page<Factura> facturas = facturaRepository.findByProveedorId(proveedorId, pageable);
        return facturas.map(facturaMapper::toResponseDTO);
    }

    /**
     * Obtiene facturas por estado
     */
    @Transactional(readOnly = true)
    public Page<FacturaResponseDTO> obtenerFacturasPorEstado(EstadoFactura estado, Pageable pageable) {
        log.info("Obteniendo facturas con estado: {}", estado);

        Page<Factura> facturas = facturaRepository.findByEstado(estado, pageable);
        return facturas.map(facturaMapper::toResponseDTO);
    }

    /**
     * Busca facturas por criterios múltiples
     */
    @Transactional(readOnly = true)
    public Page<FacturaResponseDTO> buscarFacturas(Long proveedorId, EstadoFactura estado,
                                                  BigDecimal montoMinimo, BigDecimal montoMaximo,
                                                  String descripcion, Pageable pageable) {
        log.info("Buscando facturas con criterios múltiples");

        Page<Factura> facturas = facturaRepository.buscarFacturas(
            proveedorId, estado, montoMinimo, montoMaximo, descripcion, pageable);
        return facturas.map(facturaMapper::toResponseDTO);
    }

    /**
     * Actualiza una factura existente
     */
    public FacturaResponseDTO actualizarFactura(Long id, FacturaCreateDTO facturaCreateDTO) {
        log.info("Actualizando factura con ID: {}", id);

        Factura factura = facturaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Factura no encontrada con ID: " + id));

        // Verificar que el proveedor existe
        Proveedor proveedor = proveedorRepository.findById(facturaCreateDTO.getProveedorId())
            .orElseThrow(() -> new ResourceNotFoundException(
                "Proveedor no encontrado con ID: " + facturaCreateDTO.getProveedorId()));

        // Verificar que no exista otra factura con el mismo número
        facturaRepository.findByNumeroFactura(facturaCreateDTO.getNumeroFactura())
            .filter(f -> !f.getId().equals(id))
            .ifPresent(f -> {
                throw new ResourceAlreadyExistsException(
                    "Ya existe otra factura con número: " + facturaCreateDTO.getNumeroFactura());
            });

        facturaMapper.updateEntityFromDTO(factura, facturaCreateDTO, proveedor);
        Factura facturaActualizada = facturaRepository.save(factura);

        log.info("Factura actualizada exitosamente con ID: {}", id);
        return facturaMapper.toResponseDTO(facturaActualizada);
    }

    /**
     * Cambia el estado de una factura
     */
    public FacturaResponseDTO cambiarEstadoFactura(Long id, EstadoFactura nuevoEstado) {
        log.info("Cambiando estado de factura {} a: {}", id, nuevoEstado);

        Factura factura = facturaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Factura no encontrada con ID: " + id));

        factura.setEstado(nuevoEstado);
        Factura facturaActualizada = facturaRepository.save(factura);

        log.info("Estado de factura {} actualizado a: {}", id, nuevoEstado);
        return facturaMapper.toResponseDTO(facturaActualizada);
    }

    /**
     * Elimina una factura
     */
    public void eliminarFactura(Long id) {
        log.info("Eliminando factura con ID: {}", id);

        if (!facturaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Factura no encontrada con ID: " + id);
        }

        facturaRepository.deleteById(id);
        log.info("Factura eliminada exitosamente con ID: {}", id);
    }

    /**
     * Obtiene estadísticas de facturas
     */
    @Transactional(readOnly = true)
    public EstadisticasFacturasDTO obtenerEstadisticasFacturas() {
        log.info("Obteniendo estadísticas de facturas");

        Long totalFacturas = facturaRepository.count();
        Long facturasPendientes = facturaRepository.countByEstado(EstadoFactura.PENDIENTE);
        Long facturasPagadas = facturaRepository.countByEstado(EstadoFactura.PAGADA);
        Long facturasVencidas = facturaRepository.countByEstado(EstadoFactura.VENCIDA);
        Long facturasCanceladas = facturaRepository.countByEstado(EstadoFactura.CANCELADA);

        BigDecimal montoTotal = facturaRepository.sumMontoTotal();
        BigDecimal montoPendiente = facturaRepository.sumMontoByEstado(EstadoFactura.PENDIENTE);
        BigDecimal montoPagado = facturaRepository.sumMontoByEstado(EstadoFactura.PAGADA);

        Long totalProveedoresActivos = proveedorRepository.countProveedoresActivos();

        // Calcular total con IVA usando lógica local si el Componente C no está disponible
        BigDecimal montoTotalConIva = calcularTotalConIva(
            List.of(montoTotal != null ? montoTotal : BigDecimal.ZERO));

        return EstadisticasFacturasDTO.builder()
                .totalFacturas(totalFacturas)
                .facturasPendientes(facturasPendientes)
                .facturasPagadas(facturasPagadas)
                .facturasVencidas(facturasVencidas)
                .facturasCanceladas(facturasCanceladas)
                .montoTotal(montoTotal != null ? montoTotal : BigDecimal.ZERO)
                .montoPendiente(montoPendiente != null ? montoPendiente : BigDecimal.ZERO)
                .montoPagado(montoPagado != null ? montoPagado : BigDecimal.ZERO)
                .totalProveedoresActivos(totalProveedoresActivos)
                .build();
    }

    /**
     * Calcula el total de facturas usando lógica local
     */
    @Transactional(readOnly = true)
    public BigDecimal calcularTotalFacturas(List<Long> facturaIds) {
        log.info("Calculando total de facturas: {}", facturaIds);

        List<BigDecimal> montos = facturaRepository.findAllById(facturaIds)
                .stream()
                .map(Factura::getMonto)
                .collect(Collectors.toList());

        return calcularTotal(montos);
    }

    /**
     * Genera un código único para facturas
     */
    private String generarCodigoUnico(String tipo) {
        String timestamp = String.valueOf(System.currentTimeMillis());
        String uuid = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return tipo + "-" + timestamp.substring(timestamp.length() - 6) + "-" + uuid;
    }

    /**
     * Calcula el total de una lista de montos
     */
    private BigDecimal calcularTotal(List<BigDecimal> montos) {
        return montos.stream()
                .filter(monto -> monto != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Calcula el total con IVA (18%)
     */
    private BigDecimal calcularTotalConIva(List<BigDecimal> montos) {
        BigDecimal total = calcularTotal(montos);
        BigDecimal iva = new BigDecimal("0.18");
        return total.multiply(BigDecimal.ONE.add(iva));
    }
}
