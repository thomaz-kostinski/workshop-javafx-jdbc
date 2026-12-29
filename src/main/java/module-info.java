module com.thomazperez {
  requires javafx.controls;
  requires javafx.fxml;
  requires java.sql;
  requires javafx.graphics;

  opens com.thomazperez to javafx.fxml;
  opens com.thomazperez.gui to javafx.fxml;
  opens com.thomazperez.model.entities to javafx.fxml;

  exports com.thomazperez;
  exports com.thomazperez.gui;
  exports com.thomazperez.model.entities;
}
