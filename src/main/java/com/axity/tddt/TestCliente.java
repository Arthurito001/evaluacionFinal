package main.java.com.axity.tddt;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * 
 *
 * <p>Escenarios
 * <ol>
 *   <li>Usuario y password correctos  → true</li>
 *   <li>Password inválido             → false</li>
 *   <li>Usuario no encontrado         → false</li>
 *   <li>Usuario null                  → false</li>
 *   <li>Username null                 → false</li>
 *   <li>Password null                 → false</li>
 * </ol>
 *
 * <p>Regla: escribe UNA prueba, mírala fallar (rojo), escribe el mínimo código para que pase (verde)
 * y refactoriza con las pruebas en verde.
 */
@DisplayName("ClienteService")
class UserServiceTest {

    private ClienteService clienteService;

    @BeforeEach
    void setUp() {
        clienteService = new ClienteServiceImpl();
    }

    
}