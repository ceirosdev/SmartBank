
package org.ceirosdev.bank.bank.controller;

import javafx.fxml.FXML;

import java.util.function.Consumer;

public class SidebarController {

  private Consumer<String> navigationHandler;

  public void setNavigationHandler(Consumer<String> navigationHandler) {
    this.navigationHandler = navigationHandler;
  }

  @FXML
  private void mostrarInicio() {
    navegar("inicio");
  }

  @FXML
  private void mostrarClientes() {
    navegar("clientes");
  }

  @FXML
  private void mostrarCuentas() {
    navegar("cuentas");
  }

  @FXML
  private void mostrarTransferencias() {
    navegar("transferencias");
  }

  @FXML
  private void mostrarOperaciones() {
    navegar("operaciones");
  }

  @FXML
  private void mostrarInformes() {
    navegar("informes");
  }

  private void navegar(String seccion) {
    if (navigationHandler != null) {
      navigationHandler.accept(seccion);
    }
  }
}
