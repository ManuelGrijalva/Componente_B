package com.logistica.componenteb;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

/**
 * Pruebas de integración para la aplicación ComponenteB
 */
@SpringBootTest
@ActiveProfiles("test")
@TestPropertySource(locations = "classpath:application-test.properties")
class ComponenteBApplicationTests {

    @Test
    void contextLoads() {
        // Prueba que el contexto de Spring Boot se carga correctamente
        // Esta prueba verifica que todas las dependencias están configuradas correctamente
    }
}
