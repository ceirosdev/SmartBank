
package org.ceirosdev.bank.bank.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BancoTest {

  private Banco banco;
  private Cliente cliente;
  private CuentaAhorro cuentaOrigen;
  private CuentaAhorro cuentaDestino;

  @BeforeEach
  void preparar() {

    banco = new Banco("SmartBank");

    cliente = new Cliente(
        "12345678A",
        "Carlos",
        22
    );

    cuentaOrigen = new CuentaAhorro(cliente, 1000);
    cuentaDestino = new CuentaAhorro(cliente, 500);

    cliente.agregarCuenta(cuentaOrigen);
    cliente.agregarCuenta(cuentaDestino);

    banco.agregarCliente(cliente);
  }

  // Prueba 1: transferencia correcta
  @Test
  void transferenciaCorrecta() {

    boolean resultado = banco.transferir(
        cuentaOrigen.getNumeroCuenta(),
        cuentaDestino.getNumeroCuenta(),
        200
    );

    assertTrue(resultado);
    assertEquals(800, cuentaOrigen.getSaldo());
    assertEquals(700, cuentaDestino.getSaldo());
  }

  // Prueba 2: saldo insuficiente
  @Test
  void transferenciaConSaldoInsuficiente() {

    boolean resultado = banco.transferir(
        cuentaOrigen.getNumeroCuenta(),
        cuentaDestino.getNumeroCuenta(),
        1500
    );

    assertFalse(resultado);
    assertEquals(1000, cuentaOrigen.getSaldo());
    assertEquals(500, cuentaDestino.getSaldo());
  }

  // Prueba 3: cuenta inexistente
  @Test
  void transferenciaConCuentaInexistente() {

    boolean resultado = banco.transferir(
        cuentaOrigen.getNumeroCuenta(),
        "SB9999",
        100
    );

    assertFalse(resultado);
    assertEquals(1000, cuentaOrigen.getSaldo());
    assertEquals(500, cuentaDestino.getSaldo());
  }

  // Prueba 4: superar el descubierto permitido
  @Test
  void transferenciaQueSuperaElDescubierto() {

    CuentaCorriente corriente =
        new CuentaCorriente(cliente, 100);

    cliente.agregarCuenta(corriente);

    boolean resultado = banco.transferir(
        corriente.getNumeroCuenta(),
        cuentaDestino.getNumeroCuenta(),
        301
    );

    assertFalse(resultado);
    assertEquals(100, corriente.getSaldo());
    assertEquals(500, cuentaDestino.getSaldo());
  }

  @Test
  void aplicarComisionCuentaCorriente() {
    CuentaCorriente cuenta = new CuentaCorriente(cliente, 100);
    cliente.agregarCuenta(cuenta);

    banco.aplicarComisionesMensuales();

    assertEquals(95, cuenta.getSaldo());
  }

  @Test
  void aplicarComisionCuentaAhorro() {
    banco.aplicarComisionesMensuales();

    assertEquals(998, cuentaOrigen.getSaldo());
    assertEquals(498, cuentaDestino.getSaldo());
  }

  @Test
  void cuentaJovenNoPagaComision() {
    CuentaJoven cuenta = new CuentaJoven(cliente, 100);
    cliente.agregarCuenta(cuenta);

    banco.aplicarComisionesMensuales();

    assertEquals(100, cuenta.getSaldo());
  }

  @Test
  void aplicarInteresesCuentaAhorro() {
    banco.aplicarInteresesAnuales();

    assertEquals(1030, cuentaOrigen.getSaldo(), 0.001);
    assertEquals(515, cuentaDestino.getSaldo(), 0.001);
  }

  @Test
  void aplicarInteresesCuentaJoven() {
    CuentaJoven cuenta = new CuentaJoven(cliente, 1000);
    cliente.agregarCuenta(cuenta);

    banco.aplicarInteresesAnuales();

    assertEquals(1010, cuenta.getSaldo(), 0.001);
  }

  @Test
  void transferenciaConDesbordamientoEnDestino() {

    CuentaAhorro destino = new CuentaAhorro(
        cliente,
        Double.MAX_VALUE
    );

    cliente.agregarCuenta(destino);

    double saldoOrigenInicial = cuentaOrigen.getSaldo();
    double saldoDestinoInicial = destino.getSaldo();

    boolean resultado = banco.transferir(
        cuentaOrigen.getNumeroCuenta(),
        destino.getNumeroCuenta(),
        Double.MAX_VALUE
    );

    assertFalse(resultado);

    assertEquals(saldoOrigenInicial, cuentaOrigen.getSaldo());
    assertEquals(saldoDestinoInicial, destino.getSaldo());
  }
}
