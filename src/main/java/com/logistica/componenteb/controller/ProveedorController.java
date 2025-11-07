package com.logistica.componenteb.controller;

import com.logistica.componenteb.dto.ProveedorCreateDTO;
import com.logistica.componenteb.dto.ProveedorResponseDTO;
import com.logistica.componenteb.service.ProveedorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para la gestión de proveedores
 */
@RestController
@RequestMapping("/api/proveedores")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Proveedores", description = "API para la gestión de proveedores")
public class ProveedorController {

    private final ProveedorService proveedorService;

    @Operation(
        summary = "Crear un nuevo proveedor",
        description = "Crea un nuevo proveedor en el sistema con la información proporcionada"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Proveedor creado exitosamente",
                content = @Content(schema = @Schema(implementation = ProveedorResponseDTO.class))),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "409", description = "Proveedor ya existe (RUC o email duplicado)")
    })
    @PostMapping
    public ResponseEntity<ProveedorResponseDTO> crearProveedor(
            @Valid @RequestBody ProveedorCreateDTO proveedorCreateDTO) {
        log.info("Solicitud para crear proveedor: {}", proveedorCreateDTO.getNombre());

        ProveedorResponseDTO proveedor = proveedorService.crearProveedor(proveedorCreateDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(proveedor);
    }

    @Operation(
        summary = "Obtener proveedor por ID",
        description = "Recupera la información de un proveedor específico por su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Proveedor encontrado",
                content = @Content(schema = @Schema(implementation = ProveedorResponseDTO.class))),
        @ApiResponse(responseCode = "404", description = "Proveedor no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ProveedorResponseDTO> obtenerProveedorPorId(
            @Parameter(description = "ID del proveedor", example = "1")
            @PathVariable Long id) {
        log.info("Solicitud para obtener proveedor con ID: {}", id);

        ProveedorResponseDTO proveedor = proveedorService.obtenerProveedorPorId(id);
        return ResponseEntity.ok(proveedor);
    }

    @Operation(
        summary = "Listar todos los proveedores",
        description = "Obtiene una lista paginada de todos los proveedores del sistema"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de proveedores obtenida exitosamente")
    })
    @GetMapping
    public ResponseEntity<Page<ProveedorResponseDTO>> listarProveedores(
            @Parameter(description = "Parámetros de paginación")
            @PageableDefault(size = 20, sort = "nombre") Pageable pageable,

            @Parameter(description = "Filtrar solo proveedores activos")
            @RequestParam(required = false) Boolean activo,

            @Parameter(description = "Buscar por nombre o RUC")
            @RequestParam(required = false) String busqueda) {

        log.info("Solicitud para listar proveedores - activo: {}, busqueda: {}", activo, busqueda);

        Page<ProveedorResponseDTO> proveedores;

        if (busqueda != null && !busqueda.trim().isEmpty()) {
            proveedores = proveedorService.buscarProveedores(busqueda.trim(), activo, pageable);
        } else if (activo != null && activo) {
            proveedores = proveedorService.obtenerProveedoresActivos(pageable);
        } else {
            proveedores = proveedorService.obtenerTodosLosProveedores(pageable);
        }

        return ResponseEntity.ok(proveedores);
    }

    @Operation(
        summary = "Actualizar proveedor",
        description = "Actualiza la información de un proveedor existente"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Proveedor actualizado exitosamente",
                content = @Content(schema = @Schema(implementation = ProveedorResponseDTO.class))),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "404", description = "Proveedor no encontrado"),
        @ApiResponse(responseCode = "409", description = "Conflicto con datos existentes")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ProveedorResponseDTO> actualizarProveedor(
            @Parameter(description = "ID del proveedor", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody ProveedorCreateDTO proveedorCreateDTO) {
        log.info("Solicitud para actualizar proveedor con ID: {}", id);

        ProveedorResponseDTO proveedor = proveedorService.actualizarProveedor(id, proveedorCreateDTO);
        return ResponseEntity.ok(proveedor);
    }

    @Operation(
        summary = "Eliminar proveedor",
        description = "Marca un proveedor como inactivo (eliminación lógica)"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Proveedor eliminado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Proveedor no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProveedor(
            @Parameter(description = "ID del proveedor", example = "1")
            @PathVariable Long id) {
        log.info("Solicitud para eliminar proveedor con ID: {}", id);

        proveedorService.eliminarProveedor(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
        summary = "Activar proveedor",
        description = "Reactiva un proveedor que había sido marcado como inactivo"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Proveedor activado exitosamente",
                content = @Content(schema = @Schema(implementation = ProveedorResponseDTO.class))),
        @ApiResponse(responseCode = "404", description = "Proveedor no encontrado")
    })
    @PatchMapping("/{id}/activar")
    public ResponseEntity<ProveedorResponseDTO> activarProveedor(
            @Parameter(description = "ID del proveedor", example = "1")
            @PathVariable Long id) {
        log.info("Solicitud para activar proveedor con ID: {}", id);

        ProveedorResponseDTO proveedor = proveedorService.activarProveedor(id);
        return ResponseEntity.ok(proveedor);
    }

    @Operation(
        summary = "Buscar proveedores por nombre",
        description = "Busca proveedores que contengan el texto especificado en su nombre"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Búsqueda completada exitosamente")
    })
    @GetMapping("/buscar")
    public ResponseEntity<Page<ProveedorResponseDTO>> buscarProveedoresPorNombre(
            @Parameter(description = "Nombre a buscar", example = "Distribuidora")
            @RequestParam String nombre,
            @Parameter(description = "Parámetros de paginación")
            @PageableDefault(size = 20, sort = "nombre") Pageable pageable) {

        log.info("Solicitud para buscar proveedores por nombre: {}", nombre);

        Page<ProveedorResponseDTO> proveedores = proveedorService.buscarProveedoresPorNombre(nombre, pageable);
        return ResponseEntity.ok(proveedores);
    }
}
