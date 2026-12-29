package com.thomazperez.gui;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.function.Consumer;

import com.thomazperez.App;
import com.thomazperez.gui.util.Alerts;
import com.thomazperez.model.services.DepartmentService;
import com.thomazperez.model.services.SellerService;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.MenuItem;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.VBox;

/**
 * MainViewController
 */
public class MainViewController implements Initializable {

  @FXML
  private MenuItem menuItemSeller;
  @FXML
  private MenuItem menuItemDepartment;
  @FXML
  private MenuItem menuItemAbout;

  @FXML
  public void onMenuItemSellerAction() {
    loadView("/com/thomazperez/gui/SellerList.fxml", (SellerListController controller) -> {
      controller.setSellerService(new SellerService());
      controller.updateTableView();
    });

  }

  @FXML
  public void onMenuItemDepartmentAction() {
    loadView("/com/thomazperez/gui/DepartmentList.fxml", (DepartmentListController controller) -> {
      controller.setDepartmentService(new DepartmentService());
      controller.updateTableView();
    });
  }

  @FXML
  public void onMenuItemAboutAction() {
    loadView("/com/thomazperez/gui/About.fxml", x -> {
    });
  }

  @Override
  public void initialize(URL uri, ResourceBundle rb) {
  }

  private synchronized <T> void loadView(String absoluteName, Consumer<T> initializingAction) {
    try {
      FXMLLoader loader = new FXMLLoader(getClass().getResource(absoluteName));
      VBox newVBox = loader.load();

      Scene mainScene = App.getMainScene();
      VBox mainVBox = (VBox) (((ScrollPane) mainScene.getRoot()).getContent());

      Node mainMenu = mainVBox.getChildren().get(0);
      mainVBox.getChildren().clear();
      mainVBox.getChildren().add(mainMenu);
      mainVBox.getChildren().addAll(newVBox.getChildren());

      T controller = loader.getController();
      initializingAction.accept(controller);

    } catch (IOException e) {
      Alerts.showAlert("IO Exception", "Error loading view", e.getMessage(), AlertType.ERROR);
    }
  }

}
