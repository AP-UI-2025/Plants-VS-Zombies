module org.example.plantsandzombies {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.plantsandzombies to javafx.fxml;
    exports org.example.plantsandzombies;
}