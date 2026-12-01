
package org.ceirosdev.bank.bank.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;

import org.ceirosdev.bank.bank.model.Banco;
import org.ceirosdev.bank.bank.model.Cliente;

public class ClientesController {

  @FXML
  private TextField dniField;

  @FXML
  private TextField nombreField;

  @FXML
  private TextField edadField;

  @FXML
  private Label mensajeLabel;

  @FXML
  private TableView<Cliente> clientesTable;

  @FXML
  private TableColumn<Cliente, String> dniColumn;

  @FXML
  private TableColumn<Cliente, String> nombreColumn;

  @FXML
  private TableColumn<Cliente, Integer> edadColumn;

  private Banco banco;

  // Recibimos el banco compartido desde MainController.
  public void setBanco(Banco banco) {
    this.banco = banco;
    configurarTabla();
    cargarClientes();
  }

  private void configurarTabla() {
    dniColumn.setCellValueFactory(
        celda -> new ReadOnlyStringWrapper(celda.getValue().getDni())
    );

    nombreColumn.setCellValueFactory(
        celda -> new ReadOnlyStringWrapper(celda.getValue().getNombre())
    );

    edadColumn.setCellValueFactory(
        celda -> new ReadOnlyObjectWrapper<>(celda.getValue().getEdad())
    );
  }

  private void cargarClientes() {
    clientesTable.getItems().setAll(banco.getClientes());
  }

  @FXML
  private void registrarCliente() {
    try {
      String dni = dniField.getText().trim();
      String nombre = nombreField.getText().trim();
      int edad = Integer.parseInt(edadField.getText().trim());

      Cliente cliente = new Cliente(dni, nombre, edad);

      banco.agregarCliente(cliente);

      cargarClientes();

      mensajeLabel.setText("Cliente registrado correctamente.");

      dniField.clear();
      nombreField.clear();
      edadField.clear();

    } catch (NumberFormatException e) {
      mensajeLabel.setText("La edad debe ser un número entero.");
    } catch (IllegalArgumentException e) {
      mensajeLabel.setText(e.getMessage());
    }
  }
}
