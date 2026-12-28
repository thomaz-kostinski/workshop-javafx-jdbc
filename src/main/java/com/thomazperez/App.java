package com.thomazperez;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {

  private static Scene mainScene;

  @Override
  public void start(Stage stage) {
    try {
      FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/thomazperez/gui/MainView.fxml"));
      ScrollPane scrollPane = loader.load();
      scrollPane.setFitToHeight(true);
      scrollPane.setFitToWidth(true);
      mainScene = new Scene(scrollPane);
      stage.setScene(mainScene);
      stage.setTitle("Sample JavaFX application");
      stage.show();
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  public static Scene getMainScene() {
    return mainScene;
  }

  public static void main(String[] args) {
    launch();
  }

}
