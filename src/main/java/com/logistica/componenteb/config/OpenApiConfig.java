package com.logistica.componenteb.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuración de OpenAPI 3 para documentación de la API
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Componente B - API de Proveedores y Facturas")
                        .version("1.0.0")
                        .description("""
                                Sistema de gestión de proveedores y facturas para empresa de logística.

                                Características principales:

                                Gestión de Proveedores
                                - CRUD completo de proveedores
                                - Validación de RUC único
                                - Búsqueda por nombre y RUC
                                - Activación/desactivación de proveedores

                                Gestión de Facturas
                                - CRUD completo de facturas
                                - Asociación con proveedores
                                - Control de estados (PENDIENTE, PAGADA, VENCIDA, CANCELADA)
                                - Búsqueda por múltiples criterios
                                - Estadísticas y reportes

                                Integración Circular
                                - Comunicación con Componente A
                                - Endpoint `/api/integracion/pedidos-stats` para obtener estadísticas de pedidos
                                - Uso del Componente C para cálculos compartidos

                                Tecnologías utilizadas:
                                - Spring Boot 3.2.0
                                - Java 17
                                - PostgreSQL (H2 para desarrollo)
                                - JPA/Hibernate
                                - Bean Validation
                                - WebClient para integración

                                Base de datos:
                                - Desarrollo: H2 en memoria
                                - Producción: PostgreSQL
                                - Puerto: 8082
                                """)
                        .contact(new Contact()
                                .name("Equipo de Desarrollo - Componente B")
                                .email("desarrollo@logistica.com")
                                .url("https://logistica.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8082")
                                .description("Servidor de desarrollo local"),
                        new Server()
                                .url("https://api-componente-b.logistica.com")
                                .description("Servidor de producción")
                ));
    }
}
