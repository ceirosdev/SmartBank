
package org.ceirosdev.bank.bank.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

import org.ceirosdev.bank.bank.model.Banco;

import java.io.IOException;

public class MainController {

  @FXML
  private SidebarController sidebarController;

  @FXML
  private HeaderController headerController;

  @FXML
  private StackPane contentArea;

  private Banco banco;

  @FXML
  private void initialize() {

    // Crear una única instancia del banco
    banco = new Banco("SmartBank");

    // Conectar el menú lateral con la navegación
    sidebarController.setNavigationHandler(this::mostrarPagina);

    // Mostrar la sección inicial
    mostrarPagina("inicio");
  }

  private void mostrarPagina(String seccion) {

    String archivo;
    String titulo;

    switch (seccion) {

      case "inicio" -> {
        archivo = "inicio-view.fxml";
        titulo = "Inicio";
      }

      case "clientes" -> {
        archivo = "clientes-view.fxml";
        titulo = "Gestión de clientes";
      }

      case "cuentas" -> {
        archivo = "cuentas-view.fxml";
        titulo = "Gestión de cuentas";
      }

      case "transferencias" -> {
        archivo = "transferencias-view.fxml";
        titulo = "Transferencias";
      }

      case "operaciones" -> {
        archivo = "operaciones-view.fxml";
        titulo = "Operaciones bancarias";
      }

      case "informes" -> {
        archivo = "informes-view.fxml";
        titulo = "Informes";
      }

      default -> {
        archivo = "inicio-view.fxml";
        titulo = "Inicio";
      }
    }

    try {
      String ruta = "/org/ceirosdev/bank/bank/view/pages/" + archivo;

      FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
      Parent pagina = loader.load();

      // Compartimos el banco con el controlador de clientes.
      Object controlador = loader.getController();

      if (controlador instanceof ClientesController clientesController) {
        clientesController.setBanco(banco);
      }

      if (controlador instanceof CuentasController cuentasController) {
        cuentasController.setBanco(banco);
      }

      if (controlador instanceof TransferenciasController transferenciasController) {
        transferenciasController.setBanco(banco);
      }

      if (controlador instanceof OperacionesController operacionesController) {
        operacionesController.setBanco(banco);
      }

      if (controlador instanceof InformesController informesController) {
        informesController.setBanco(banco);
      }

      contentArea.getChildren().setAll(pagina);

      headerController.setTitulo(titulo);

    } catch (IOException e) {
      throw new RuntimeException("No se pudo cargar la página: " + archivo, e);
    }
  }

  public Banco getBanco() {
    return banco;
  }
}
