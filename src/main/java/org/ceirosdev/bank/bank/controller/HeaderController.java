
package org.ceirosdev.bank.bank.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HeaderController {

  @FXML
  private Label tituloLabel;

  public void setTitulo(String titulo) {
    tituloLabel.setText(titulo);
  }
}
