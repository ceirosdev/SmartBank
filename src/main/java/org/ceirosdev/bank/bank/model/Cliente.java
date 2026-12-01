
package org.ceirosdev.bank.bank.model;

import java.util.ArrayList;

public class Cliente {

  private String dni;
  private String nombre;
  private int edad;
  private ArrayList<Cuenta> cuentas;

  // Constructor principal
  public Cliente(String dni, String nombre, int edad) {
    this.dni = dni;
    this.nombre = nombre;
    this.edad = edad;
    this.cuentas = new ArrayList<>();
  }

  // Constructor sobrecargado
  public Cliente(String dni, String nombre) {
    this(dni, nombre, 18);
  }

  // Añadir una cuenta al cliente

  public void agregarCuenta(Cuenta cuenta) {

    if (cuenta == null) {
      throw new IllegalArgumentException(
          "La cuenta no puede ser nula."
      );
    }

    if (cuenta.getTitular() != this) {
      throw new IllegalArgumentException(
          "La cuenta no pertenece a este cliente."
      );
    }

    if (cuentas.contains(cuenta)) {
      throw new IllegalArgumentException(
          "Esta cuenta ya está registrada en el cliente."
      );
    }

    cuentas.add(cuenta);
  }


  // Mostrar las cuentas asociadas
  public void mostrarCuentas() {
    for (Cuenta cuenta : cuentas) {
      System.out.println(cuenta);
    }
  }

  // Getters
  public String getDni() {
    return dni;
  }

  public String getNombre() {
    return nombre;
  }

  public int getEdad() {
    return edad;
  }

  public ArrayList<Cuenta> getCuentas() {
    return cuentas;
  }

  @Override
  public String toString() {
    return nombre + " (" + dni + ")";
  }
}
