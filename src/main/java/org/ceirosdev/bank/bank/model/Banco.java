
package org.ceirosdev.bank.bank.model;

import java.util.ArrayList;

public class Banco {

  private String nombre;
  private ArrayList<Cliente> clientes;

  public Banco(String nombre) {

    if (nombre == null || nombre.isBlank()) {
      throw new IllegalArgumentException(
          "El nombre del banco no puede estar vacío."
      );
    }

    this.nombre = nombre;
    this.clientes = new ArrayList<>();
  }

  // Agregar un cliente al banco
  public void agregarCliente(Cliente cliente) {

    if (cliente == null) {
      throw new IllegalArgumentException(
          "El cliente no puede ser nulo."
      );
    }

    if (cliente.getDni() == null || cliente.getDni().isBlank()) {
      throw new IllegalArgumentException(
          "El DNI no puede estar vacío."
      );
    }

    if (cliente.getNombre() == null || cliente.getNombre().isBlank()) {
      throw new IllegalArgumentException(
          "El nombre del cliente no puede estar vacío."
      );
    }

    if (cliente.getEdad() < 0) {
      throw new IllegalArgumentException(
          "La edad no puede ser negativa."
      );
    }

    if (buscarCliente(cliente.getDni()) != null) {
      throw new IllegalArgumentException(
          "Ya existe un cliente con ese DNI."
      );
    }

    clientes.add(cliente);
  }

  // Buscar un cliente por DNI
  public Cliente buscarCliente(String dni) {

    if (dni == null || dni.isBlank()) {
      return null;
    }

    for (Cliente cliente : clientes) {

      if (cliente.getDni().trim()
          .equalsIgnoreCase(dni.trim())) {
        return cliente;
      }
    }

    return null;
  }

  // Buscar una cuenta por su número
  public Cuenta buscarCuenta(String numero) {

    if (numero == null || numero.isBlank()) {
      return null;
    }

    for (Cliente cliente : clientes) {
      for (Cuenta cuenta : cliente.getCuentas()) {

        if (cuenta.getNumeroCuenta()
            .equalsIgnoreCase(numero.trim())) {
          return cuenta;
        }
      }
    }

    return null;
  }


  public boolean transferir(String numeroOrigen,
                            String numeroDestino,
                            double cantidad) {

    // Validar la cantidad
    if (!Double.isFinite(cantidad) || cantidad <= 0) {
      return false;
    }

    // Buscar las cuentas
    Cuenta origen = buscarCuenta(numeroOrigen);
    Cuenta destino = buscarCuenta(numeroDestino);

    // Comprobar que ambas cuentas existen
    if (origen == null || destino == null) {
      return false;
    }

    // Evitar transferencias a la misma cuenta
    if (origen == destino) {
      return false;
    }

    // Comprobar que el ingreso en destino no producirá Infinity
    double nuevoSaldoDestino = destino.consultarSaldo() + cantidad;

    if (!Double.isFinite(nuevoSaldoDestino)) {
      return false;
    }

    // Retirar dinero de origen
    if (!origen.retirar(cantidad)) {
      return false;
    }

    // Ingresar dinero en destino
    destino.ingresar(cantidad);

    return true;
  }


  // Mostrar todos los clientes
  public void mostrarClientes() {

    if (clientes.isEmpty()) {
      System.out.println("No hay clientes registrados.");
      return;
    }

    for (Cliente cliente : clientes) {
      System.out.println(cliente);
    }
  }

  public void aplicarComisionesMensuales() {
    for (Cliente cliente : clientes) {
      for (Cuenta cuenta : cliente.getCuentas()) {

        double comision = cuenta.calcularComision();

        if (comision > 0) {
          cuenta.retirar(comision);
        }
      }
    }
  }

  public void aplicarInteresesAnuales() {
    for (Cliente cliente : clientes) {
      for (Cuenta cuenta : cliente.getCuentas()) {

        if (cuenta instanceof Rentable rentable) {
          rentable.aplicarIntereses();
        }
      }
    }
  }

  public String getNombre() {
    return nombre;
  }

  public ArrayList<Cliente> getClientes() {
    return clientes;
  }

  @Override
  public String toString() {
    return "Banco{" +
        "nombre='" + nombre + '\'' +
        ", numero de clientes=" + clientes.size() +
        '}';
  }
}
