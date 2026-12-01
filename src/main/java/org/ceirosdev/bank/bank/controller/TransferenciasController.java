
package org.ceirosdev.bank.bank.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import org.ceirosdev.bank.bank.model.Banco;
import org.ceirosdev.bank.bank.model.Cliente;
import org.ceirosdev.bank.bank.model.Cuenta;

public class TransferenciasController {

  @FXML
  private ComboBox<Cuenta> cuentaOrigenCombo;

  @FXML
  private ComboBox<Cuenta> cuentaDestinoCombo;

  @FXML
  private TextField cantidadField;

  @FXML
  private Label mensajeLabel;

  private Banco banco;

  public void setBanco(Banco banco) {
    this.banco = banco;

    cargarCuentas();

  }

  private void cargarCuentas() {

    cuentaOrigenCombo.getItems().clear();
    cuentaDestinoCombo.getItems().clear();

    for (Cliente cliente : banco.getClientes()) {

      for (Cuenta cuenta : cliente.getCuentas()) {

        cuentaOrigenCombo.getItems().add(cuenta);
        cuentaDestinoCombo.getItems().add(cuenta);

      }
    }
  }

  @FXML
  private void realizarTransferencia() {

    try {

      Cuenta origen = cuentaOrigenCombo.getValue();
      Cuenta destino = cuentaDestinoCombo.getValue();

      if (origen == null || destino == null) {
        throw new IllegalArgumentException(
            "Debes seleccionar las cuentas de origen y destino."
        );
      }

      if (origen == destino) {
        throw new IllegalArgumentException(
            "Las cuentas deben ser diferentes."
        );
      }

      double cantidad = Double.parseDouble(
          cantidadField.getText().trim()
      );

      boolean realizada = banco.transferir(
          origen.getNumeroCuenta(),
          destino.getNumeroCuenta(),
          cantidad
      );

      if (realizada) {

        mensajeLabel.setText(
            "Transferencia realizada correctamente."
        );

        cantidadField.clear();

      } else {

        mensajeLabel.setText(
            "No se pudo realizar la transferencia. Comprueba el saldo disponible."
        );

      }

    } catch (NumberFormatException e) {

      mensajeLabel.setText(
          "Introduce una cantidad numérica válida."
      );

    } catch (IllegalArgumentException e) {

      mensajeLabel.setText(e.getMessage());

    }
  }
}
