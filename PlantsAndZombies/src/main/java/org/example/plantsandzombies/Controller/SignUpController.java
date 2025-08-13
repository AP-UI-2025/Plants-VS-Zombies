package org.example.plantsandzombies.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.plantsandzombies.Model.Database;
import org.example.plantsandzombies.Model.Player;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;


public class SignUpController {


    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField ageField;

    @FXML
    private TextField emailField;

    @FXML
    private Label messageLabel;

    public static Map<String, Player> users = new HashMap<>();
    private static int idCounter = 1000;

    public void handleSignUp(ActionEvent event) {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();
        String ageText = ageField.getText().trim();
        String email = emailField.getText().trim();


        if (username.isEmpty() || password.isEmpty() || ageText.isEmpty() || email.isEmpty()) {
            messageLabel.setText("Please fill in all fields.");
            return;
        }

        if (users.containsKey(username)) {
            messageLabel.setText("Username already exists.");
            return;
        }

        if (!isValidEmail(email)) {
            messageLabel.setText("Invalid email format.");
            return;
        }

        int age;
        try {
            age = Integer.parseInt(ageText);
        } catch (NumberFormatException e) {
            messageLabel.setText("Age must be a number.");
            return;
        }

        Player user = new Player(username, password, idCounter++, age, email, 0);
        try (Connection conn = Database.connect()) {
            String sql = "INSERT INTO users (username, password, age, email, score) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setInt(3, age);
            stmt.setString(4, email);
            stmt.setInt(5, 0);
            stmt.executeUpdate();

            ResultSet generatedKeys = stmt.getGeneratedKeys();
            if (generatedKeys.next()) {
                int generatedId = generatedKeys.getInt(1);
                user.setId(generatedId);

            }

            messageLabel.setText("Sign up successful!");
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/plantsandzombies/Home.fxml"));
                Parent root = loader.load();

                HomeController controller = loader.getController();
                controller.setUser(user);

                Stage stage = new Stage();
                stage.initModality(Modality.APPLICATION_MODAL);
                stage.setTitle("Home");
                Scene scene = new Scene(root);
                stage.setScene(scene);
                org.example.plantsandzombies.Util.StageUtil.makeFullScreen(stage, scene);
                stage.show();


                ((Stage) messageLabel.getScene().getWindow()).close();
            } catch (IOException e) {
                e.printStackTrace();
                messageLabel.setText("Failed to load Home page.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            messageLabel.setText("Error saving user.");
        }
        messageLabel.setText("Sign up successful!");
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[\\w-\\.+]+@[\\w-]+\\.[a-z]{2,4}$";
        return Pattern.matches(emailRegex, email);
    }

    public void handleBack(ActionEvent event) {
        ((Stage) messageLabel.getScene().getWindow()).close();
    }
}

