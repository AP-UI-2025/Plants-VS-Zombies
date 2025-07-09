module org.example.plantsandzombies {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens org.example.plantsandzombies to javafx.fxml;
    exports org.example.plantsandzombies.Controller;
    opens org.example.plantsandzombies.Controller to javafx.fxml;
    exports org.example.plantsandzombies.Model;
    opens org.example.plantsandzombies.Model to javafx.fxml;
    exports org.example.plantsandzombies.View;
    opens org.example.plantsandzombies.View to javafx.fxml;
}