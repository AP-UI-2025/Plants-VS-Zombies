module org.example.plantsandzombies {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.media;

    opens org.example.plantsandzombies.View to javafx.fxml;
    opens org.example.plantsandzombies.Model to javafx.base;

    exports org.example.plantsandzombies.View;
    exports org.example.plantsandzombies.Controller;
    exports org.example.plantsandzombies.Model;
    opens org.example.plantsandzombies to javafx.fxml;
    exports org.example.plantsandzombies.Model.Zombie;
    opens org.example.plantsandzombies.Model.Zombie to javafx.base;
    opens org.example.plantsandzombies.Controller to javafx.base, javafx.fxml;
    exports org.example.plantsandzombies.Model.Shoot;
    opens org.example.plantsandzombies.Model.Shoot to javafx.base;
}
