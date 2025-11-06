package es.upm.grise.prof.curso2025.integrador1;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CuentaBancariaTest {

    // Mock con id e importe (para pruebas de saldo)
    private Operacion op(long id, double importe) {
        Operacion o = mock(Operacion.class);
        when(o.getId()).thenReturn(id);
        when(o.getImporte()).thenReturn(importe);
        return o;
    }

    // Mock solo con id (para prueba de duplicados; no stubbear importe)
    private Operacion opId(long id) {
        Operacion o = mock(Operacion.class);
        when(o.getId()).thenReturn(id);
        return o;
    }

    @Test
    @DisplayName("Sin operaciones, el saldo actual es el saldo inicial")
    void saldoInicialSinOperaciones() throws Exception {
        CuentaBancaria c = new CuentaBancaria("ES00", 100.0);
        assertEquals(100.0, c.getSaldoActual(), 1e-6);
    }

    @Test
    @DisplayName("Añadir operación nula lanza OperacionNulaException")
    void addOperacionNulaLanzaExcepcion() {
        CuentaBancaria c = new CuentaBancaria("ES00", 100.0);
        assertThrows(OperacionNulaException.class, () -> c.addOperacion(null));
    }

    @Test
    @DisplayName("No se permiten operaciones con id duplicado")
    void operacionesDuplicadasLanzanExcepcion() throws Exception {
        CuentaBancaria c = new CuentaBancaria("ES00", 100.0);
        c.addOperacion(opId(1L));  // primera operación válida (solo id)
        assertThrows(OperacionDuplicadaException.class, () -> c.addOperacion(opId(1L)));
        // El saldo permanece inalterado
        assertEquals(100.0, c.getSaldoActual(), 1e-6);
    }

    @Test
    @DisplayName("El saldo actual suma correctamente los importes")
    void getSaldoActualSumaImportes() throws Exception {
        CuentaBancaria c = new CuentaBancaria("ES00", 100.0);
        c.addOperacion(op(10L, 50.0));   // +50
        c.addOperacion(op(11L, -30.0));  // -30
        assertEquals(120.0, c.getSaldoActual(), 1e-6);
    }

    @Test
    @DisplayName("Si no admite descubierto y el saldo queda negativo, lanza SaldoNegativoException")
    void saldoNegativoSinDescubiertoLanzaExcepcion() throws Exception {
        CuentaBancaria c = new CuentaBancaria("ES00", 10.0);
        c.addOperacion(op(1L, -5.0));   // saldo 5
        c.addOperacion(op(2L, -10.0));  // dejaría saldo -5
        assertThrows(SaldoNegativoException.class, c::getSaldoActual);
    }

}

