
package org.ceirosdev.bank.bank;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SmartBankApplication extends Application {

  @Override
  public void start(Stage stage) throws IOException {

    FXMLLoader fxmlLoader = new FXMLLoader(
        SmartBankApplication.class.getResource(
            "view/main-view.fxml"
        )
    );

    Scene scene = new Scene(fxmlLoader.load());

    stage.setTitle("SmartBank");
    stage.setScene(scene);
    stage.setMinWidth(700);
    stage.setMinHeight(450);
    stage.show();
  }
}
