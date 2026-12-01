
package org.ceirosdev.bank.bank.controller;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import org.ceirosdev.bank.bank.model.Banco;
import org.ceirosdev.bank.bank.model.Cliente;
import org.ceirosdev.bank.bank.model.Cuenta;
import org.ceirosdev.bank.bank.model.CuentaAhorro;
import org.ceirosdev.bank.bank.model.CuentaCorriente;
import org.ceirosdev.bank.bank.model.CuentaJoven;

public class CuentasController {

  @FXML
  private ComboBox<Cliente> clienteCombo;

  @FXML
  private ComboBox<String> tipoCuentaCombo;

  @FXML
  private TextField saldoInicialField;

  @FXML
  private Label mensajeCuentaLabel;

  @FXML
  private TableView<Cuenta> cuentasTable;

  @FXML
  private TableColumn<Cuenta, String> numeroCuentaColumn;

  @FXML
  private TableColumn<Cuenta, String> tipoCuentaColumn;

  @FXML
  private TableColumn<Cuenta, Double> saldoCuentaColumn;

  private Banco banco;

  public void setBanco(Banco banco) {
    this.banco = banco;

    configurarTabla();

    clienteCombo.getItems().setAll(banco.getClientes());

    tipoCuentaCombo.getItems().setAll(
        "Corriente",
        "Ahorro",
        "Joven"
    );

    clienteCombo.setOnAction(event -> cargarCuentas());
  }

  private void configurarTabla() {

    numeroCuentaColumn.setCellValueFactory(
        celda -> new ReadOnlyStringWrapper(
            celda.getValue().getNumeroCuenta()
        )
    );

    tipoCuentaColumn.setCellValueFactory(celda -> {

      Cuenta cuenta = celda.getValue();
      String tipo;

      if (cuenta instanceof CuentaCorriente) {
        tipo = "Corriente";
      } else if (cuenta instanceof CuentaAhorro) {
        tipo = "Ahorro";
      } else {
        tipo = "Joven";
      }

      return new ReadOnlyStringWrapper(tipo);
    });

    saldoCuentaColumn.setCellValueFactory(
        celda -> new ReadOnlyObjectWrapper<>(
            celda.getValue().getSaldo()
        )
    );
  }

  private void cargarCuentas() {

    cuentasTable.getItems().clear();

    Cliente cliente = clienteCombo.getValue();

    if (cliente != null) {
      cuentasTable.getItems().setAll(cliente.getCuentas());
    }
  }

  @FXML
  private void crearCuenta() {

    try {

      Cliente cliente = clienteCombo.getValue();

      if (cliente == null) {
        throw new IllegalArgumentException(
            "Debes seleccionar un cliente."
        );
      }

      String tipo = tipoCuentaCombo.getValue();

      if (tipo == null) {
        throw new IllegalArgumentException(
            "Debes seleccionar un tipo de cuenta."
        );
      }

      double saldo = Double.parseDouble(
          saldoInicialField.getText().trim()
      );

      Cuenta cuenta;

      switch (tipo) {

        case "Corriente" ->
            cuenta = new CuentaCorriente(cliente, saldo);

        case "Ahorro" ->
            cuenta = new CuentaAhorro(cliente, saldo);

        case "Joven" ->
            cuenta = new CuentaJoven(cliente, saldo);

        default ->
            throw new IllegalArgumentException(
                "Tipo de cuenta no válido."
            );
      }

      cliente.agregarCuenta(cuenta);

      cargarCuentas();

      mensajeCuentaLabel.setText(
          "Cuenta creada correctamente."
      );

      saldoInicialField.clear();

    } catch (NumberFormatException e) {

      mensajeCuentaLabel.setText(
          "El saldo debe ser un número válido."
      );

    } catch (IllegalArgumentException e) {

      mensajeCuentaLabel.setText(e.getMessage());
    }
  }
}
