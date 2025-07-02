module org.example.plantsvszombies {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.plantsvszombies to javafx.fxml;
    exports org.example.plantsvszombies;
}