import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.VBox;
import org.example.plantsandzombies.Model.User;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class HomeController {
    @FXML private Label welcomeLabel;
    @FXML private VBox levelsBox;

    private User currentUser;

    public void initialize() {
        Media sound = new Media(getClass().getResource("/resources/org/example/plantsandzombies/music/musiccc.mp3").toExternalForm());
        mediaPlayer = new MediaPlayer(sound);
        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        mediaPlayer.play();
    }

    public void setUser(User user) {
        this.currentUser = user;
        welcomeLabel.setText("Hi " + user.getUsername() + " 🌟Score:  " + user.getScore());
    }

    private MediaPlayer mediaPlayer;
    @FXML private Button btnToggleMusic;

    @FXML
    public void handleDayMode() {
        showLevels("Day");
    }

    @FXML
    public void handleNightMode() {
        showLevels("Night");
    }

    private void showLevels(String mode) {
        levelsBox.getChildren().clear();
        levelsBox.setVisible(true);
        int unlockedLevel = currentUser.getHighestLevel(mode);
        for (int i = 1; i <= 6; i++) {
            Button levelBtn = new Button(mode + "- Stage " + i);
            levelBtn.setDisable(i > unlockedLevel);
            int finalI = i;
            levelBtn.setOnAction(e -> startLevel(mode, finalI));
            levelsBox.getChildren().add(levelBtn);
        }
    }

    private void startLevel(String mode, int level) {
        System.out.println("Start level " + level + " in mode " + mode);
        currentUser.addScore(1000);
        currentUser.unlockNextLevel(mode, level + 1);
    }

    @FXML
    public void handleScoreTable() {

    }

    @FXML
    public void handleSettings() {

    }

    @FXML
    private void handleToggleMusic() {
        if (mediaPlayer.getStatus() == MediaPlayer.Status.PLAYING) {
            mediaPlayer.pause();
            btnToggleMusic.setText("🔊Play music");
        } else {
            mediaPlayer.play();
            btnToggleMusic.setText("🔇Display music");
        }
    }

}

public void main() {
}


