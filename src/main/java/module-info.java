module com.thomazperez {
  requires javafx.controls;
  requires javafx.fxml;

  opens com.thomazperez to javafx.fxml;
  opens com.thomazperez.gui to javafx.fxml;

  exports com.thomazperez;
}
