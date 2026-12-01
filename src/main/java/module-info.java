module org.ceirosdev.bank.bank {

  requires javafx.controls;
  requires javafx.fxml;

  requires org.controlsfx.controls;
  requires kotlin.stdlib;

  opens org.ceirosdev.bank.bank to javafx.fxml;
  exports org.ceirosdev.bank.bank;
  exports org.ceirosdev.bank.bank.controller;
  opens org.ceirosdev.bank.bank.controller to javafx.fxml;
}