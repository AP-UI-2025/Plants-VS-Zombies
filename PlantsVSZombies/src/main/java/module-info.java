module org.example.plantsvszombies {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens org.example.plantsvszombies to javafx.fxml;
    exports org.example.plantsvszombies;
}