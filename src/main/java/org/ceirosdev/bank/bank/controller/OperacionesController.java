
package org.ceirosdev.bank.bank.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import org.ceirosdev.bank.bank.model.Banco;
import org.ceirosdev.bank.bank.model.Cliente;
import org.ceirosdev.bank.bank.model.Cuenta;

public class OperacionesController {

  @FXML
  private ComboBox<Cuenta> cuentaCombo;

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
    cuentaCombo.getItems().clear();

    for (Cliente cliente : banco.getClientes()) {
      cuentaCombo.getItems().addAll(cliente.getCuentas());
    }
  }

  @FXML
  private void realizarIngreso() {
    try {
      Cuenta cuenta = cuentaCombo.getValue();

      if (cuenta == null) {
        throw new IllegalArgumentException(
            "Debes seleccionar una cuenta."
        );
      }

      double cantidad = Double.parseDouble(
          cantidadField.getText().trim()
      );

      cuenta.ingresar(cantidad);

      mensajeLabel.setText(
          "Ingreso realizado correctamente. Nuevo saldo: "
              + String.format("%.2f €", cuenta.consultarSaldo())
      );

      cantidadField.clear();

    } catch (NumberFormatException e) {
      mensajeLabel.setText("Introduce una cantidad numérica válida.");
    } catch (IllegalArgumentException e) {
      mensajeLabel.setText(e.getMessage());
    }
  }

  @FXML
  private void realizarRetirada() {
    try {
      Cuenta cuenta = cuentaCombo.getValue();

      if (cuenta == null) {
        throw new IllegalArgumentException(
            "Debes seleccionar una cuenta."
        );
      }

      double cantidad = Double.parseDouble(
          cantidadField.getText().trim()
      );

      boolean realizada = cuenta.retirar(cantidad);

      if (realizada) {
        mensajeLabel.setText(
            "Retirada realizada correctamente. Nuevo saldo: "
                + String.format("%.2f €", cuenta.consultarSaldo())
        );

        cantidadField.clear();

      } else {
        mensajeLabel.setText(
            "Retirada rechazada. Comprueba el saldo disponible "
                + "o el límite de descubierto."
        );
      }

    } catch (NumberFormatException e) {
      mensajeLabel.setText("Introduce una cantidad numérica válida.");
    } catch (IllegalArgumentException e) {
      mensajeLabel.setText(e.getMessage());
    }
  }

  @FXML
  private void consultarSaldo() {
    Cuenta cuenta = cuentaCombo.getValue();

    if (cuenta == null) {
      mensajeLabel.setText("Debes seleccionar una cuenta.");
      return;
    }

    mensajeLabel.setText(
        "Saldo actual: "
            + String.format("%.2f €", cuenta.consultarSaldo())
    );
  }
}
