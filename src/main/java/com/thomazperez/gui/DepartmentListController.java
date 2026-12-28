package com.thomazperez.gui;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import com.thomazperez.App;
import com.thomazperez.model.entities.Department;
import com.thomazperez.model.services.DepartmentService;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

/**
 * DepartmentListController
 */
public class DepartmentListController implements Initializable {

  private DepartmentService departmentService;

  @FXML
  private TableView<Department> tableViewDepartment;

  @FXML
  private TableColumn<Department, Integer> tableColumnId;

  @FXML
  private TableColumn<Department, String> tableColumnName;

  @FXML
  private Button btNew;

  @FXML
  public void onBtNewAction() {
    System.out.println("onBtNewAction");
  }

  private ObservableList<Department> observableList;

  @Override
  public void initialize(URL url, ResourceBundle rb) {
    initializeNodes();
  }

  public void setDepartmentService(DepartmentService departmentService) {
    this.departmentService = departmentService;
  }

  private void initializeNodes() {
    tableColumnId.setCellValueFactory(new PropertyValueFactory<>("id"));
    tableColumnName.setCellValueFactory(new PropertyValueFactory<>("name"));
    Stage stage = (Stage) App.getMainScene().getWindow();
    tableViewDepartment.prefHeightProperty().bind(stage.heightProperty());
  }

  public void updateTableView() {
    if (departmentService == null) {
      throw new IllegalStateException("Service was null");
    }
    List<Department> list = departmentService.findAll();
    observableList = FXCollections.observableArrayList(list);
    tableViewDepartment.setItems(observableList);
  }

}
