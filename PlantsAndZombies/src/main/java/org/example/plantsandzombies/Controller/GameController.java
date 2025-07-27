package org.example.plantsandzombies.Controller;
import javafx.animation.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Bounds;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.example.plantsandzombies.Model.*;
import org.example.plantsandzombies.Model.Shoot.*;
import org.example.plantsandzombies.Model.Zombie.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class GameController {


    @FXML
    private GridPane gameGrid;
    @FXML
    private Label sunCounter;
    @FXML
    private HBox plantBar;
    @FXML
    private Button btnBack;
    @FXML
    private ImageView backgroundImage;
    @FXML
    private StackPane gameRoot;
    @FXML
    private AnchorPane gamePane;
    @FXML
    private Pane waveBarFill;
    @FXML
    private ImageView zombieIcon;

    @FXML
    private Label waveAnnouncementLabel;

    @FXML
    private ImageView brainIcon1;
    @FXML
    private ImageView brainIcon2;
    @FXML
    private ImageView brainIcon3;

    private List<ImageView> brainIcons;
    private Image repeaterImg, repeaterGif;
    private Image wallNutImg, wallNutGif, wallNutDamaged1, wallNutDamaged2;
    private Image snowPeaImg, snowPeaGif;
    private Image cherryBombImg, cherryBombGif;
    private Image puffShroomImg, puffShroomGif;
    private Image sunShroomImg, sunShroomGif;
    private Image fumeShroomImg, fumeShroomGif;
    private Image iceShroomImg, iceShroomGif;
    private Image doomShroomImg, doomShroomGif;
    private Image scaredyShroomImg, scaredyShroomGif;
    private Image scaredyShroomScaredGif;

    private User currentUser;
    private int currentSun = 50;
    private PlantChoice selectedPlant = null;
    private Image peashooterImg;
    private Image peashooterGif;
    private Image sunflowerImg;
    private Image sunflowerGif;
    private final List<Zombie> zombies = new ArrayList<>();
    private Timeline zombieSpawner;
    private final List<LawnMower> lawnMowers = new ArrayList<>();
    private String gameMode;
    private int stageNumber;
    private int totalZombiesToSpawn;
    private int spawnedZombies = 0;
    private int killedZombies = 0;
    private int wavesCount;
    private final double totalGameTime = 60;


    @FXML
    private void initialize() {
        System.out.println("Initializing with gameMode: " + gameMode);

        if (gameMode == null) {
            System.err.println("Warning: gameMode is null! Using default 'Day' mode");
            gameMode = "Day";
        }

        System.out.println(stageNumber);
        if (stageNumber == 3) {
            currentUser.unlockPlant("PuffShroom");
            currentUser.unlockPlant("SunShroom");
        }
        sunCounter.setText("     🌞50");
        gameGrid.setStyle("-fx-background-color: transparent;");
        backgroundImage.fitWidthProperty().bind(gameRoot.widthProperty());
        backgroundImage.fitHeightProperty().bind(gameRoot.heightProperty());


        wallNutDamaged1 = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/Wallnut_cracked1.gif"));
        wallNutDamaged2 = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/Wallnut_cracked2.gif"));

        peashooterImg = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plantscard/Peashooter.png"));
        peashooterGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/peashooter.gif"));

        sunflowerImg = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plantscard/SunFlower.png"));
        sunflowerGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/sunflower.gif"));

        repeaterImg = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plantscard/repeater.png"));
        repeaterGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/repeater.gif"));

        wallNutImg = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plantscard/WallNut.png"));
        wallNutGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/wallnut.gif"));

        snowPeaImg = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plantscard/SnowPea.png"));
        snowPeaGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/snowpea.gif"));

        cherryBombImg = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plantscard/cherryBomb.png"));
        cherryBombGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/cherryBomb.gif"));

        puffShroomImg = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plantscard/PuffShroom.png"));
        puffShroomGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/puffShroom.gif"));

        sunShroomImg = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plantscard/SunShroom.png"));
        sunShroomGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/SunShroom.gif"));

        fumeShroomImg = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plantscard/fumeShroom.png"));
        fumeShroomGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/fumeShroom.gif"));

        iceShroomImg = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plantscard/IceShroom.png"));
        iceShroomGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/iceShroom.gif"));

        doomShroomImg = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plantscard/doomShroom.png"));
        doomShroomGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/doomShroom.gif"));

        scaredyShroomImg = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plantscard/ScaredyShroom.png"));
        scaredyShroomGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/scaredyShroom.gif"));
        scaredyShroomScaredGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/scaredyShroomHide.gif"));

        initGrid();
        initLawnMowers();
        startSunDrops();
        PauseTransition initialDelay = new PauseTransition(Duration.seconds(32));
        startZombieSpawner();
        initialDelay.setOnFinished(e -> spawnZombieWithDelay());
        initialDelay.play();


        brainIcons = List.of(brainIcon1, brainIcon2, brainIcon3);

        for (ImageView brain : brainIcons) {
            brain.setImage(new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/images/brain.png")));
            brain.setVisible(false);
        }
        zombieIcon.setImage(new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/images/waveZombie.png")));

        Timeline wave1 = new Timeline(new KeyFrame(Duration.seconds(totalGameTime / (wavesCount + 1)), e -> spawnWave(1)));
        Timeline wave2 = new Timeline(new KeyFrame(Duration.seconds(2 * totalGameTime / (wavesCount + 1)), e -> spawnWave(2)));
        Timeline wave3 = new Timeline(new KeyFrame(Duration.seconds(3 * totalGameTime / (wavesCount + 1)), e -> spawnWave(3)));

        wave1.play();
        if (wavesCount == 2) wave2.play();
        if (wavesCount == 3) wave3.play();
    }

    public void manualInitialize() {
        initialize();
    }

    private void setBackgroundBasedOnMode() {
        try {
            String imagePath = (gameMode != null && gameMode.equals("Night"))
                    ? "/org/example/plantsandzombies/images/night.jpg"
                    : "/org/example/plantsandzombies/images/day.jpg";

            backgroundImage.setImage(new Image(getClass().getResourceAsStream(imagePath)));
        } catch (Exception e) {
            System.err.println("Error loading background image: " + e.getMessage());
            backgroundImage.setImage(new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/images/day.jpg")));
        }
    }

    public void setMode(String mode) {
        this.gameMode = mode;
        System.out.println("Setting game mode to: " + mode);
        setBackgroundBasedOnMode();

        if (gameGrid != null) {
            initGrid();
        }
    }

    public void setLevel(int stage) {
        this.stageNumber = stage;
        this.wavesCount = Math.min(3, stageNumber);
        int totalZombies = 0;
        for (int wave = 1; wave <= wavesCount; wave++) {
            totalZombies += 7 + wave * 2;
        }
        this.totalZombiesToSpawn = totalZombies;

    }

    public void setUser(User user) {
        this.currentUser = user;
        this.currentUser.loadUserDataFromDB();
        loadUnlockedPlants();
        updateSunCounter();
        currentUser.saveProgressToDB();
        loadUnlockedPlants();
        currentUser.saveProgressToDB();
    }

    private void initLawnMowers() {
        for (int i = 0; i < 5; i++) {
            LawnMower mower = new LawnMower();
            mower.setLayoutX(20);
            mower.setLayoutY(140 + i * 120);
            gamePane.getChildren().add(mower);
            lawnMowers.add(mower);
        }
    }

    private void addPlantToBar(String name, Image icon, int cost, double attackSpeed,int attackPower, int health) {
        ImageView imgView = new ImageView(icon);
        imgView.setFitWidth(80);
        imgView.setFitHeight(70);

        Label costLabel = new Label("☀" + cost);
        costLabel.setStyle("-fx-text-fill: yellow; -fx-font-weight: bold;");
        VBox box = new VBox(imgView, costLabel);

        box.setSpacing(5);
        box.setStyle("-fx-alignment: center; -fx-border-color: transparent; -fx-border-width: 3; -fx-border-radius: 10;");

        box.setOnMouseClicked(e -> {
            selectedPlant = new PlantChoice(name, icon, cost, attackSpeed,attackPower, health);

            for (Node child : plantBar.getChildren()) {
                if (child instanceof VBox) {
                    child.setStyle("-fx-alignment: center; -fx-border-color: transparent; -fx-border-width: 3; -fx-border-radius: 10;");
                }
            }

            box.setStyle("-fx-alignment: center; -fx-border-color: yellow; -fx-border-width: 1; -fx-border-radius: 5; -fx-effect: dropshadow(gaussian, yellow, 1, 0.8, 0, 0);");
        });

        plantBar.getChildren().add(box);
    }


    private void initGrid() {
        int rows = 5;
        int cols = 9;
        boolean isNightMode = "Night".equalsIgnoreCase(gameMode);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                Pane cell = new Pane();
                String color;
                if (isNightMode) {
                    color = (i + j) % 2 == 0 ? "#2d4a2d" : "green";
                } else {
                    color = (i + j) % 2 == 0 ? "green" : "#006400";
                }
                cell.setStyle("-fx-background-color: " + color + "; -fx-border-color: #567d46;");
                cell.setPrefSize(120, 120);
                cell.setOnMouseClicked(e -> handleCellClick(cell));

                gameGrid.add(cell, j, i);
            }
        }
    }

    private void handleCellClick(Pane cell) {
        if (selectedPlant == null) return;
        if (!cell.getChildren().isEmpty()) return;
        if (currentSun < selectedPlant.getCost()) {
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
            alert.setTitle("Not enough Sun");
            alert.setHeaderText(null);
            alert.setContentText("Collect more sun honey:)");
            alert.showAndWait();
            return;
        }

        ImageView plantImage = null;
        if (selectedPlant.getName().equals("Peashooter")) {
            plantImage = new ImageView(peashooterGif);
            plantImage.setFitHeight(100);
            plantImage.setFitWidth(100);
            startShooting(cell);
        } else if (selectedPlant.getName().equals("Sunflower")) {
            plantImage = new ImageView(sunflowerGif);
            plantImage.setFitHeight(100);
            plantImage.setFitWidth(100);
            startSunProduction(cell);
        } else if (selectedPlant.getName().equals("Repeater")) {
            plantImage = new ImageView(repeaterGif);
            plantImage.setFitHeight(100);
            plantImage.setFitWidth(100);
            startShootingRepeater(cell);
        } else if (selectedPlant.getName().equals("WallNut")) {
            plantImage = new ImageView(wallNutGif);
            plantImage.setFitHeight(90);
            plantImage.setFitWidth(90);
            plantImage.setUserData(selectedPlant.getHealth());

        } else if (selectedPlant.getName().equals("SnowPea")) {
            plantImage = new ImageView(snowPeaGif);
            plantImage.setFitHeight(98);
            plantImage.setFitWidth(98);
            startShootingSnow(cell);
        } else if (selectedPlant.getName().equals("CherryBomb")) {
            plantImage = new ImageView(cherryBombGif);
            plantImage.setFitHeight(80);
            plantImage.setFitWidth(80);
            startCherryBombExplosion(cell, plantImage);
        } else if (selectedPlant.getName().equals("PuffShroom")) {
            plantImage = new ImageView(puffShroomGif);
            plantImage.setFitHeight(90);
            plantImage.setFitWidth(60);
            startPuffShooting(cell);
        } else if (selectedPlant.getName().equals("SunShroom")) {
            plantImage = new ImageView(sunShroomGif);
            plantImage.setFitHeight(60);
            plantImage.setFitWidth(57);
            startSunShroom(cell);
        } else if (selectedPlant.getName().equals("FumeShroom")) {
            plantImage = new ImageView(fumeShroomGif);
            plantImage.setFitHeight(110);
            plantImage.setFitWidth(100);
            startFumeShooting(cell);
        } else if (selectedPlant.getName().equals("IceShroom")) {
            plantImage = new ImageView(iceShroomGif);
            plantImage.setFitHeight(90);
            plantImage.setFitWidth(90);
            freezeAllZombies(cell, plantImage);
        } else if (selectedPlant.getName().equals("DoomShroom")) {
            plantImage = new ImageView(doomShroomGif);
            plantImage.setFitHeight(90);
            plantImage.setFitWidth(90);
            startDoomShroomExplosion(cell, plantImage);

        } else if (selectedPlant.getName().equals("ScaredyShroom")) {
            plantImage = new ImageView(scaredyShroomGif);
            plantImage.setFitHeight(110);
            plantImage.setFitWidth(90);
            startScaredyShooting(cell);
            checkScaredyShroomFear(cell, plantImage);
        } else {
            plantImage = new ImageView(selectedPlant.getIcon());
        }

        if (plantImage != null) {
            plantImage.setLayoutX((cell.getPrefWidth() - plantImage.getFitWidth()) / 2);
            plantImage.setLayoutY((cell.getPrefHeight() - plantImage.getFitHeight()) / 2);
            cell.getChildren().add(plantImage);
        }

        currentSun -= selectedPlant.getCost();
        updateSunCounter();
        System.out.println("Clicked on grid cell. Selected plant: " + (selectedPlant == null ? "null" : selectedPlant.getName()));
    }

    private void freezeAllZombies(Pane cell, ImageView plantImage) {
        ScaleTransition explode = new ScaleTransition(Duration.seconds(1), plantImage);
        explode.setByX(0.25);
        explode.setByY(0.25);
        explode.setOnFinished(e -> {
            freezeAllZombies();

            PauseTransition removePlant = new PauseTransition(Duration.seconds(1));
            removePlant.setOnFinished(ev -> cell.getChildren().remove(plantImage));
            removePlant.play();
        });
        explode.play();
    }

    private void freezeAllZombies() {
        List<Image> originalImages = new ArrayList<>();
        List<Double> originalSpeeds = new ArrayList<>();

        Image frozenImage = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/freezeZombie.png"));

        for (Zombie zombie : zombies) {
            originalImages.add(zombie.getImage());
            originalSpeeds.add(zombie.getSpeed());

            zombie.setImage(frozenImage);
            zombie.setSpeed(0);

            zombie.setFitWidth(160);
            zombie.setFitHeight(230);
        }

        PauseTransition unfreeze = new PauseTransition(Duration.seconds(5));
        unfreeze.setOnFinished(e -> {
            for (int i = 0; i < zombies.size(); i++) {
                Zombie z = zombies.get(i);
                if (i < originalImages.size()) {
                    z.setImage(originalImages.get(i));
                    z.setSpeed(originalSpeeds.get(i));
                }
            }
        });
        unfreeze.play();

    }


    private void updateSunCounter() {
        sunCounter.setText("     🌞" + currentSun);
    }

    private void startSunDrops() {
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(15), e -> {
                    if (!isSunDropping && gameMode.equals("Day")) {
                        dropSun();
                    }
                })
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    private boolean isSunDropping = false;

    //خورشید هایی که در طول روز پایین می ابند
    private void dropSun() {
        if (isSunDropping) return;
        isSunDropping = true;
        if (gameMode.equals("Night")) {
            return;
        }
        ImageView sun = new ImageView(new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/images/sun.gif")));
        sun.setFitWidth(90);
        sun.setFitHeight(90);

        double startX = 100 + new Random().nextDouble() * 700;
        double endY = 350 + new Random().nextDouble() * 300;
        sun.setLayoutX(startX);
        sun.setLayoutY(-60);

        gamePane.getChildren().add(sun);

        TranslateTransition transition = new TranslateTransition(Duration.seconds(10), sun);
        transition.setToY(endY + 60);
        transition.play();

        PauseTransition hide = new PauseTransition(Duration.seconds(20));
        hide.setOnFinished(e -> gamePane.getChildren().remove(sun));
        hide.play();

        sun.setOnMouseClicked(e -> {
            currentSun += 25;
            updateSunCounter();
            gamePane.getChildren().remove(sun);
            hide.stop();
            isSunDropping = false;
        });
    }

    @FXML
    public void handleBack() {
        stopAllGameProcesses();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/plantsandzombies/Home.fxml"));
            Parent root = loader.load();

            HomeController homeController = loader.getController();
            homeController.setUser(currentUser);

            Stage stage = (Stage) btnBack.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void stopAllGameProcesses() {
        // توقف تایمرهای زامبی‌ها
        if (zombieSpawner != null) {
            zombieSpawner.stop();
        }

        // توقف حرکت تمام زامبی‌ها
        for (Zombie zombie : zombies) {
            Node zombieNode = (Node) zombie;
            Timeline timeline = (Timeline) zombieNode.getProperties().get("movementTimeline");
            if (timeline != null) {
                timeline.stop();
            }
        }

        // توقف تمام شلیک‌ها
        for (Node node : gameGrid.getChildren()) {
            if (node instanceof Pane pane) {
                for (Node child : pane.getChildren()) {
                    if (child.getProperties().containsKey("shootingTimeline")) {
                        Timeline timeline = (Timeline) child.getProperties().get("shootingTimeline");
                        timeline.stop();
                    }
                }
            }
        }

        // توقف تولید خورشید
        for (Node node : gamePane.getChildren()) {
            if (node.getProperties().containsKey("sunProductionTimeline")) {
                Timeline timeline = (Timeline) node.getProperties().get("sunProductionTimeline");
                timeline.stop();
            }
        }

        // توقف افتادن خورشیدها
        for (Node node : gamePane.getChildren()) {
            if (node instanceof ImageView && node.getProperties().containsKey("sunTransition")) {
                TranslateTransition transition = (TranslateTransition) node.getProperties().get("sunTransition");
                transition.stop();
            }
        }
    }

    //برای گل افتابگردان
    private void startSunProduction(Pane cell) {
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(15), e -> {
            ImageView sun = new ImageView(new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/images/sun.gif")));
            sun.setFitWidth(90);
            sun.setFitHeight(90);


            sun.setLayoutX((cell.getPrefWidth() - sun.getFitWidth()) / 2);
            sun.setLayoutY((cell.getPrefHeight() - sun.getFitHeight()) / 2 - 20);

            cell.getChildren().add(sun);

            TranslateTransition transition = new TranslateTransition(Duration.seconds(2), sun);
            transition.setByY(55);
            transition.play();

            PauseTransition hide = new PauseTransition(Duration.seconds(20));
            hide.setOnFinished(ev -> cell.getChildren().remove(sun));
            hide.play();

            sun.setOnMouseClicked(ev -> {

                currentSun += 25;
                updateSunCounter();
                cell.getChildren().remove(sun);
                hide.stop();
            });
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    //برای گیاه قارچ
    private void startSunShroom(Pane cell) {
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(10), e -> {
            ImageView sun = new ImageView(new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/images/sun.gif")));
            sun.setFitWidth(65);
            sun.setFitHeight(65);


            sun.setLayoutX((cell.getPrefWidth() - sun.getFitWidth()) / 2);
            sun.setLayoutY((cell.getPrefHeight() - sun.getFitHeight()) / 2 - 20);

            cell.getChildren().add(sun);

            TranslateTransition transition = new TranslateTransition(Duration.seconds(2), sun);
            transition.setByY(55);
            transition.play();

            PauseTransition hide = new PauseTransition(Duration.seconds(20));
            hide.setOnFinished(ev -> cell.getChildren().remove(sun));
            hide.play();

            sun.setOnMouseClicked(ev -> {

                currentSun += 15;
                updateSunCounter();
                cell.getChildren().remove(sun);
                hide.stop();
            });
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    private void startZombieSpawner() {
        zombieSpawner = new Timeline(new KeyFrame(Duration.seconds(15), e -> {
            spawnZombie();

            int nextSpawnDelay = 8 + new Random().nextInt(8);
            zombieSpawner.getKeyFrames().setAll(new KeyFrame(Duration.seconds(nextSpawnDelay), this::spawnZombieWrapper));
        }));
        zombieSpawner.setCycleCount(Timeline.INDEFINITE);
        zombieSpawner.play();
        if (spawnedZombies >= totalZombiesToSpawn) {
            zombieSpawner.stop();
        }
    }

    private void spawnZombieWrapper(javafx.event.ActionEvent e) {
        spawnZombie();
    }

    int sum = 0;

    private void spawnZombie() {
        if (spawnedZombies >= totalZombiesToSpawn) return;
        spawnedZombies++;
        if (sum == 0) {
            playStartZombie();
            sum++;
        }
        updateWaveProgressBar();

        int row = new Random().nextInt(5);
        Image zombieImage;
        Zombie zombie = null;

        int type = new Random().nextInt(4);
        switch (type) {
            case 0:
                zombieImage = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/Zombie.gif"));
                zombie = new SimpleZombie(zombieImage);
                break;
            case 1:
                zombieImage = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/flagzombie.gif"));
                zombie = new FlagZombie(zombieImage);
                break;
            case 2:
                zombieImage = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/ConeheadZombie.gif"));
                zombie = new ConeheadZombie(zombieImage);
                break;
            case 3:
                zombieImage = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/ScreenDoorZombie.gif"));
                zombie = new ScreenDoorZombie(zombieImage);
                break;
        }

        if (zombie != null) {
            zombie.setLayoutY(60 + row * 120);
            zombie.setLayoutX(1100);

            gamePane.getChildren().add(zombie);
            zombies.add(zombie);

            moveZombie(zombie);
        }
    }


    private void moveZombie(Zombie zombie) {
        Timeline movement = new Timeline(new KeyFrame(Duration.millis(20), e -> {

            if (checkCollisionWithPlant(zombie)) {
                return; // زامبی مشغول خوردن گیاهه، حرکت نداره
            }

            if (zombie.isAttacking()) {
                return; // امنیت بیشتر: اگر حمله داره، حرکت نکنه
            }

            if (checkCollisionWithLawnMower(zombie)) {
                ((Timeline) e.getSource()).stop();
                return; // ماشین فعال شد، انیمیشن حرکت متوقف میشه
            }

            // حرکت به سمت چپ
            if (zombie.getLayoutX() < 30) {
                gameOver();
                ((Timeline) e.getSource()).stop();
                return;
            }
            zombie.setLayoutX(zombie.getLayoutX() - zombie.getSpeed());
        }));
        movement.setCycleCount(Timeline.INDEFINITE);
        movement.play();
    }


    private boolean checkCollisionWithPlant(Zombie zombie) {
        int zombieRow = (int) ((zombie.getLayoutY() - 60) / 120);

        for (Node node : gameGrid.getChildren()) {
            if (node instanceof Pane pane && !pane.getChildren().isEmpty()) {
                Integer plantRow = GridPane.getRowIndex(pane);
                if (plantRow == null) plantRow = 0;

                if (zombieRow != plantRow) continue;

                Node plant = pane.getChildren().get(0);

                Bounds zombieBounds = zombie.localToScene(zombie.getBoundsInLocal());
                Bounds plantBounds = plant.localToScene(plant.getBoundsInLocal());

                double zombieX = zombie.getLayoutX();
                double plantX = plant.getParent().getLayoutX() + plant.getLayoutX();

                if (isNear(zombieX, plantX, 50)) {
                    if (!zombie.isAttacking()) {
                        zombie.setAttacking(true);
                        startEating(zombie, pane, plant);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private boolean isNear(double a, double b, double threshold) {
        return Math.abs(a - b) < threshold;
    }


    private boolean checkCollisionWithLawnMower(Zombie zombie) {
        int rowIndex = (int) ((zombie.getLayoutY() - 60) / 120);
        if (rowIndex >= 0 && rowIndex < lawnMowers.size()) {
            LawnMower mower = lawnMowers.get(rowIndex);
            if (!mower.isUsed() && zombie.getBoundsInParent().intersects(mower.getBoundsInParent())) {
                activateLawnMower(mower, rowIndex);
                return true;
            }
        }
        return false;
    }


    private void startEating(Zombie zombie, Pane pane, Node plant) {
        int plantHealth = selectedPlant.getHealth();
        plant.setUserData(plantHealth);

        boolean isWallNut = selectedPlant.getName().equals("WallNut");
        ImageView plantImageView = isWallNut ? (ImageView) plant : null;

        Timeline eating = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            int currentHealth = (int) plant.getUserData();
            currentHealth -= 20; // آسیب هر بار گاز زدن
            plant.setUserData(currentHealth);

            // تغییر تصویر WallNut بر اساس سلامتی
            if (isWallNut && plantImageView != null) {
                if (currentHealth <= 250 && currentHealth > 100) {
                    plantImageView.setImage(wallNutDamaged1);
                } else if (currentHealth <= 100 && currentHealth > 0) {
                    plantImageView.setImage(wallNutDamaged2);
                }
            }

            if (currentHealth <= 0) {
                // گیاه از بین رفته
                pane.getChildren().remove(plant);
                zombie.setAttacking(false);
                ((Timeline) e.getSource()).stop();
            }
        }));
        eating.setCycleCount(Timeline.INDEFINITE);
        eating.play();
        playEatingSound();
    }

    private void playEatingSound() {
        String soundPath = getClass().getResource("/org/example/plantsandzombies/music/eating.mp3").toString();
        javafx.scene.media.Media media = new javafx.scene.media.Media(soundPath);
        javafx.scene.media.MediaPlayer player = new javafx.scene.media.MediaPlayer(media);
        player.play();
    }

    private void activateLawnMower(LawnMower mower, int rowIndex) {
        mower.setUsed(true);
        mower.activate();
        mower.setLayoutX(mower.getLayoutX() + 7);
        Timeline mow = new Timeline(new KeyFrame(Duration.millis(25), e -> {
            mower.setLayoutX(mower.getLayoutX() + 3);
            mower.setLayoutY(60 + rowIndex * 120 + 80);
            List<Zombie> zombiesToRemove = new ArrayList<>();
            int mowerRow = rowIndex;

            for (Zombie z : new ArrayList<>(zombies)) {
                int zombieRow = (int) ((z.getLayoutY() - 60) / 120);
                if (zombieRow == mowerRow && z.getLayoutX() < mower.getLayoutX() + 100) {
                    gamePane.getChildren().remove(z);
                    zombiesToRemove.add(z);
                }
            }
            zombies.removeAll(zombiesToRemove);

            if (mower.getLayoutX() > 1400) {
                gamePane.getChildren().remove(mower);
                lawnMowers.set(rowIndex, null);
            }

        }));
        mow.setCycleCount(Timeline.INDEFINITE);
        mow.play();
    }

    private void startShooting(Pane cell) {
        double shootingInterval = selectedPlant.getAttackSpeed();
        Timeline shooter = new Timeline(new KeyFrame(Duration.seconds(shootingInterval), e -> {
            Integer rowIndex = GridPane.getRowIndex(cell);
            final Integer rowIndexFinal = (rowIndex == null) ? 0 : rowIndex;

            boolean hasZombieInRow = zombies.stream().anyMatch(z -> {
                int zombieRow = (int) ((z.getLayoutY() - 60) / 120);
                return zombieRow == rowIndexFinal && !z.isDead();
            });

            if (!hasZombieInRow) return;

            Bullet bullet = new Bullet();
            bullet.setLayoutX(cell.getLayoutX() + gameGrid.getLayoutX() + 5);
            bullet.setLayoutY(cell.getLayoutY() + gameGrid.getLayoutY() + 20);
            gamePane.getChildren().add(bullet);

            Timeline move = new Timeline(new KeyFrame(Duration.millis(20), ev -> {
                bullet.setLayoutX(bullet.getLayoutX() + 3);

                for (Zombie z : new ArrayList<>(zombies)) {
                    if (!bullet.hasHit() && z.getBoundsInParent().intersects(bullet.getBoundsInParent())) {
                        playPengShoot();
                        bullet.markHit();
                        z.takeDamage(10);
                        gamePane.getChildren().remove(bullet);

                        if (z.isDead()) {
                            showZombieDeath(z);
                        }

                        ((Timeline) ev.getSource()).stop();
                        return;
                    }
                }


                if (bullet.getLayoutX() > 1400) {
                    gamePane.getChildren().remove(bullet);
                    ((Timeline) ev.getSource()).stop();
                }
            }));
            move.setCycleCount(Timeline.INDEFINITE);
            move.play();
        }));
        shooter.setCycleCount(Timeline.INDEFINITE);
        shooter.play();
    }

    private void startPuffShooting(Pane cell) {
        double shootingInterval = selectedPlant.getAttackSpeed();
        Timeline shooter = new Timeline(new KeyFrame(Duration.seconds(shootingInterval), e -> {
            Integer rowIndex = GridPane.getRowIndex(cell);
            final Integer rowIndexFinal = (rowIndex == null) ? 0 : rowIndex;

            // پیدا کردن زامبی‌های نزدیک (در محدوده 3 خانه)
            List<Zombie> nearbyZombies = zombies.stream()
                    .filter(z -> {
                        int zombieRow = (int) ((z.getLayoutY() - 60) / 120);
                        return zombieRow == rowIndexFinal && !z.isDead() &&
                                isZombieNear(cell, z, 3); // بررسی فاصله زامبی
                    })
                    .collect(Collectors.toList());

            if (nearbyZombies.isEmpty()) return; // اگر زامبی نزدیک نبود، شلیک نکن

            PuffShooter bullet = new PuffShooter();
            bullet.setLayoutX(cell.getLayoutX() + gameGrid.getLayoutX() + 5);
            bullet.setLayoutY(cell.getLayoutY() + gameGrid.getLayoutY() + 50);
            gamePane.getChildren().add(bullet);

            Timeline move = new Timeline(new KeyFrame(Duration.millis(20), ev -> {
                bullet.setLayoutX(bullet.getLayoutX() + 3);

                for (Zombie z : new ArrayList<>(zombies)) {
                    if (!bullet.hasHit() && z.getBoundsInParent().intersects(bullet.getBoundsInParent())) {
                        playFumeShoot();
                        bullet.markHit();
                        z.takeDamage(5);
                        gamePane.getChildren().remove(bullet);

                        if (z.isDead()) {
                            showZombieDeath(z);
                        }

                        ((Timeline) ev.getSource()).stop();
                        return;
                    }
                }

                if (bullet.getLayoutX() > cell.getLayoutX() + gameGrid.getLayoutX() + 360) { // محدوده شلیک: 3 خانه (هر خانه 120 پیکسل)
                    gamePane.getChildren().remove(bullet);
                    ((Timeline) ev.getSource()).stop();
                }
            }));
            move.setCycleCount(Timeline.INDEFINITE);
            move.play();
        }));
        shooter.setCycleCount(Timeline.INDEFINITE);
        shooter.play();
    }

    // متد کمکی برای بررسی فاصله زامبی
    private boolean isZombieNear(Pane cell, Zombie zombie, int maxCells) {
        Bounds cellBounds = cell.localToScene(cell.getBoundsInLocal());
        double cellRightEdge = cellBounds.getMaxX(); // لبه راست سلول گیاه

        Bounds zombieBounds = zombie.localToScene(zombie.getBoundsInLocal());
        double zombieX = zombieBounds.getMinX(); // موقعیت X زامبی

        // فاصله زامبی از گیاه (بر حسب تعداد خانه‌ها)
        double distance = (zombieX - cellRightEdge) / 120; // هر خانه 120 پیکسل عرض دارد

        // اگر زامبی در maxCells خانه جلوتر باشد
        return distance <= maxCells && distance >= 0;
    }

    private void startScaredyShooting(Pane cell) {
        double shootingInterval = selectedPlant.getAttackSpeed();

        Timeline shooter = new Timeline(new KeyFrame(Duration.seconds(shootingInterval), e -> {
            // فقط اگر گیاه در حالت عادی است شلیک کند
            for (Node node : cell.getChildren()) {
                if (node instanceof ImageView imgView && imgView.getImage().equals(scaredyShroomGif)) {
                    Integer rowIndex = GridPane.getRowIndex(cell);
                    final Integer rowIndexFinal = (rowIndex == null) ? 0 : rowIndex;

                    boolean hasZombieInRow = zombies.stream().anyMatch(z -> {
                        int zombieRow = (int) ((z.getLayoutY() - 60) / 120);
                        return zombieRow == rowIndexFinal && !z.isDead();
                    });

                    if (!hasZombieInRow) return;

                    PuffShooter bullet = new PuffShooter();
                    bullet.setLayoutX(cell.getLayoutX() + gameGrid.getLayoutX() + 5);
                    bullet.setLayoutY(cell.getLayoutY() + gameGrid.getLayoutY() + 50);
                    gamePane.getChildren().add(bullet);

                    Timeline move = new Timeline(new KeyFrame(Duration.millis(20), ev -> {
                        bullet.setLayoutX(bullet.getLayoutX() + 3);

                        for (Zombie z : new ArrayList<>(zombies)) {
                            if (!bullet.hasHit() && z.getBoundsInParent().intersects(bullet.getBoundsInParent())) {
                                playFumeShoot();
                                bullet.markHit();
                                z.takeDamage(15);
                                gamePane.getChildren().remove(bullet);

                                if (z.isDead()) {
                                    showZombieDeath(z);
                                }

                                ((Timeline) ev.getSource()).stop();
                                return;
                            }
                        }

                        if (bullet.getLayoutX() > 1400) {
                            gamePane.getChildren().remove(bullet);
                            ((Timeline) ev.getSource()).stop();
                        }
                    }));
                    move.setCycleCount(Timeline.INDEFINITE);
                    move.play();
                }
            }
        }));
        shooter.setCycleCount(Timeline.INDEFINITE);
        shooter.play();

        // ذخیره تایمر شلیک در properties سلول
        cell.getProperties().put("shootingTimeline", shooter);
    }

    private void checkScaredyShroomFear(Pane cell, ImageView plantImage) {

        Timeline fearChecker = new Timeline(new KeyFrame(Duration.seconds(0.3), e -> {
            Integer rowIndex = GridPane.getRowIndex(cell);
            if (rowIndex == null) rowIndex = 0;

            // محاسبه موقعیت گیاه در صفحه
            Bounds plantBounds = plantImage.localToScene(plantImage.getBoundsInLocal());
            double plantRightEdge = plantBounds.getMaxX();

            // بررسی وجود زامبی در محدوده دو خانه (حدود 240 پیکسل)
            boolean zombieNearby = zombies.stream()
                    .filter(z -> !z.isDead())
                    .anyMatch(z -> {
                        Bounds zombieBounds = z.localToScene(z.getBoundsInLocal());
                        double zombieX = zombieBounds.getMinX();
                        return zombieX < plantRightEdge + 120 && zombieX > plantRightEdge - 120;
                    });

            if (zombieNearby) {
                // حالت ترسیده - تغییر به تصویر نشسته
                if (!plantImage.getImage().equals(scaredyShroomScaredGif)) {
                    plantImage.setImage(scaredyShroomScaredGif);
                    plantImage.setFitHeight(80); // ارتفاع کمتر برای حالت نشسته

                    // توقف شلیک
                    if (cell.getProperties().containsKey("shootingTimeline")) {
                        Timeline shootingTimeline = (Timeline) cell.getProperties().get("shootingTimeline");
                        shootingTimeline.stop();
                        cell.getProperties().remove("shootingTimeline");
                    }
                }
            } else {
                // حالت عادی - بازگشت به تصویر ایستاده
                if (!plantImage.getImage().equals(scaredyShroomGif)) {
                    plantImage.setImage(scaredyShroomGif);
                    plantImage.setFitHeight(105); // ارتفاع اصلی

                    // شروع مجدد شلیک فقط اگر قبلاً شلیک نمی‌کرده
                    if (!cell.getProperties().containsKey("shootingTimeline")) {
                        startScaredyShooting(cell);
                    }
                }
            }
        }));
        fearChecker.setCycleCount(Timeline.INDEFINITE);
        fearChecker.play();

        // ذخیره تایمر برای مدیریت بعدی
        plantImage.getProperties().put("fearCheckerTimeline", fearChecker);
    }


    private void startFumeShooting(Pane cell) {
        double shootingInterval = selectedPlant.getAttackSpeed();

        Timeline shooter = new Timeline(new KeyFrame(Duration.seconds(shootingInterval), e -> {
            Integer rowIndex = GridPane.getRowIndex(cell);
            final Integer rowIndexFinal = (rowIndex == null) ? 0 : rowIndex;

            boolean hasZombieInRow = zombies.stream().anyMatch(z -> {
                int zombieRow = (int) ((z.getLayoutY() - 60) / 120);
                return zombieRow == rowIndexFinal && !z.isDead();
            });

            if (!hasZombieInRow) return;

            FumeShooter bullet = new FumeShooter();
            bullet.setLayoutX(cell.getLayoutX() + gameGrid.getLayoutX() + 5);
            bullet.setLayoutY(cell.getLayoutY() + gameGrid.getLayoutY() + 20);
            gamePane.getChildren().add(bullet);

            Timeline move = new Timeline(new KeyFrame(Duration.millis(20), ev -> {
                bullet.setLayoutX(bullet.getLayoutX() + 3);

                for (Zombie z : new ArrayList<>(zombies)) {
                    if (!bullet.hasHit() && z.getBoundsInParent().intersects(bullet.getBoundsInParent())) {
                        playFumeShoot();
                        bullet.markHit();
                        z.takeDamage(15);
                        gamePane.getChildren().remove(bullet);

                        if (z.isDead()) {
                            showZombieDeath(z);
                        }

                        ((Timeline) ev.getSource()).stop();
                        return;
                    }
                }


                if (bullet.getLayoutX() > 1400) {
                    gamePane.getChildren().remove(bullet);
                    ((Timeline) ev.getSource()).stop();
                }
            }));
            move.setCycleCount(Timeline.INDEFINITE);
            move.play();
        }));
        shooter.setCycleCount(Timeline.INDEFINITE);
        shooter.play();
    }

    private void startShootingSnow(Pane cell) {
        double shootingInterval = selectedPlant.getAttackSpeed();

        Timeline shooter = new Timeline(new KeyFrame(Duration.seconds(shootingInterval), e -> {
            Integer rowIndex = GridPane.getRowIndex(cell);
            final Integer rowIndexFinal = (rowIndex == null) ? 0 : rowIndex;

            boolean hasZombieInRow = zombies.stream().anyMatch(z -> {
                int zombieRow = (int) ((z.getLayoutY() - 60) / 120);
                return zombieRow == rowIndexFinal && !z.isDead();
            });

            if (!hasZombieInRow) return;

            SnowBullet bullet = new SnowBullet();
            bullet.setLayoutX(cell.getLayoutX() + gameGrid.getLayoutX() + 5);
            bullet.setLayoutY(cell.getLayoutY() + gameGrid.getLayoutY() + 20);
            gamePane.getChildren().add(bullet);

            Timeline move = new Timeline(new KeyFrame(Duration.millis(20), ev -> {
                bullet.setLayoutX(bullet.getLayoutX() + 3);

                for (Zombie z : new ArrayList<>(zombies)) {
                    if (!bullet.hasHit() && z.getBoundsInParent().intersects(bullet.getBoundsInParent())) {
                        playPengShoot();
                        bullet.markHit();

                        // آسیب به زامبی
                        z.takeDamage(selectedPlant.getAttackPower());

                        // کاهش سرعت + تغییر رنگ به آبی
                        double originalSpeed = z.getOriginalSpeed();
                        z.setSpeed(originalSpeed * 0.5);

                        // ایجاد افکت رنگ آبی
                        ColorAdjust freezeEffect = new ColorAdjust();
                        freezeEffect.setHue(-0.7); // مقدار منفی = رنگ آبی
                        freezeEffect.setSaturation(0.5); // افزایش اشباع رنگ
                        z.setEffect(freezeEffect); // اعمال افکت روی زامبی

                        // بازگشت به حالت عادی بعد از ۵ ثانیه
                        PauseTransition resetSpeed = new PauseTransition(Duration.seconds(8));
                        resetSpeed.setOnFinished(event -> {
                            if (!z.isDead()) {
                                z.setSpeed(originalSpeed);
                                z.setEffect(null); // حذف افکت رنگ
                            }
                        });
                        resetSpeed.play();

                        gamePane.getChildren().remove(bullet);

                        if (z.isDead()) {
                            showZombieDeath(z);
                        }

                        ((Timeline) ev.getSource()).stop();
                        return;
                    }
                }

                if (bullet.getLayoutX() > 1400) {
                    gamePane.getChildren().remove(bullet);
                    ((Timeline) ev.getSource()).stop();
                }
            }));
            move.setCycleCount(Timeline.INDEFINITE);
            move.play();
        }));
        shooter.setCycleCount(Timeline.INDEFINITE);
        shooter.play();
    }


    private void startShootingRepeater(Pane cell) {

        Timeline shooter = new Timeline(new KeyFrame(Duration.seconds(3), e -> {
            Integer rowIndex = GridPane.getRowIndex(cell);
            final Integer rowIndexFinal = (rowIndex == null) ? 0 : rowIndex;

            boolean hasZombieInRow = zombies.stream().anyMatch(z -> {
                int zombieRow = (int) ((z.getLayoutY() - 60) / 120);
                return zombieRow == rowIndexFinal && !z.isDead();
            });

            if (!hasZombieInRow) return;

            RepeaterBullet firstBullet = new RepeaterBullet();
            firstBullet.setLayoutX(cell.getLayoutX() + gameGrid.getLayoutX() + 5);
            firstBullet.setLayoutY(cell.getLayoutY() + gameGrid.getLayoutY() + 20);
            gamePane.getChildren().add(firstBullet);

            Timeline moveFirstBullet = new Timeline(new KeyFrame(Duration.millis(20), ev -> {
                firstBullet.setLayoutX(firstBullet.getLayoutX() + 3);
                for (Zombie z : new ArrayList<>(zombies)) {
                    if (!firstBullet.hasHit() && z.getBoundsInParent().intersects(firstBullet.getBoundsInParent())) {
                        playPengShoot();
                        firstBullet.markHit();
                        z.takeDamage(20);
                        gamePane.getChildren().remove(firstBullet);
                        if (z.isDead()) {
                            showZombieDeath(z);
                        }
                        ((Timeline) ev.getSource()).stop();
                        return;
                    }
                }

                if (firstBullet.getLayoutX() > 1400) {
                    gamePane.getChildren().remove(firstBullet);
                    ((Timeline) ev.getSource()).stop();
                }
            }));
            moveFirstBullet.setCycleCount(Timeline.INDEFINITE);
            moveFirstBullet.play();

            Timeline shootSecondBullet = new Timeline(new KeyFrame(Duration.seconds(0.5), ev -> {
                RepeaterBullet secondBullet = new RepeaterBullet();
                secondBullet.setLayoutX(cell.getLayoutX() + gameGrid.getLayoutX() + 10);
                secondBullet.setLayoutY(cell.getLayoutY() + gameGrid.getLayoutY() + 20);
                gamePane.getChildren().add(secondBullet);

                Timeline moveSecondBullet = new Timeline(new KeyFrame(Duration.millis(20), ev2 -> {
                    secondBullet.setLayoutX(secondBullet.getLayoutX() + 3);
                    for (Zombie z : new ArrayList<>(zombies)) {
                        if (!secondBullet.hasHit() && z.getBoundsInParent().intersects(secondBullet.getBoundsInParent())) {
                            playPengShoot();
                            secondBullet.markHit();
                            z.takeDamage(20);
                            gamePane.getChildren().remove(secondBullet);
                            if (z.isDead()) {
                                showZombieDeath(z);
                            }
                            ((Timeline) ev2.getSource()).stop();
                            return;
                        }
                    }

                    if (secondBullet.getLayoutX() > 1400) {
                        gamePane.getChildren().remove(secondBullet);
                        ((Timeline) ev2.getSource()).stop();
                    }
                }));
                moveSecondBullet.setCycleCount(Timeline.INDEFINITE);
                moveSecondBullet.play();
            }));

            shootSecondBullet.setCycleCount(1);
            shootSecondBullet.play();
        }));

        shooter.setCycleCount(Timeline.INDEFINITE);
        shooter.play();
    }

    private void showZombieDeath(Zombie z) {
        Image deadZombieGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/Dienormal1.gif"));
        z.setImage(deadZombieGif);
        z.setFitWidth(270);
        z.setFitHeight(180);

        FadeTransition fadeOut = new FadeTransition(Duration.seconds(5), z);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> {
            z.setImage(deadZombieGif);
            z.setFitWidth(270);
            z.setFitHeight(180);
            gamePane.getChildren().remove(z);
            zombies.remove(z);
            killedZombies++;
            if (killedZombies >= totalZombiesToSpawn) {
                levelWon();
            }
        });

        fadeOut.play();
    }


    private void spawnZombieWithDelay() {
        spawnZombie();
        int delay = 8 + new Random().nextInt(8);
        PauseTransition pause = new PauseTransition(Duration.seconds(delay));
        pause.setOnFinished(e -> spawnZombieWithDelay());
        pause.play();
    }

    private boolean levelWonCalled = false;

    private void levelWon() {
        if (levelWonCalled) return;
        levelWonCalled = true;

        if (zombieSpawner != null) zombieSpawner.stop();
        currentUser.incrementWins();
        currentUser.setStagesCompleted(currentUser.getStagesCompleted() + 1);
        currentUser.addScore(1000);
        currentUser.setCurrentLevel(stageNumber + 1);
        currentUser.unlockNextLevel(gameMode, stageNumber + 1);
        currentUser.saveProgressToDB();

        if (stageNumber == 1) {
            currentUser.unlockPlant("Repeater");
            currentUser.unlockPlant("WallNut");
        }
        if (stageNumber == 2) {
            currentUser.unlockPlant("SnowPea");
            currentUser.unlockPlant("CherryBomb");
        }

        System.out.println("Current game mode: " + gameMode + "Stage: " + stageNumber);
        if (gameMode.equals("Night") && stageNumber == 1) {
            currentUser.unlockPlant("FumeShroom");
            currentUser.unlockPlant("IceShroom");
        }
        if (gameMode.equals("Night") && stageNumber == 2) {
            currentUser.unlockPlant("DoomShroom");
            currentUser.unlockPlant("ScaredyShroom");
        }


        loadUnlockedPlants();

        currentUser.saveProgressToDB();

        playWinUser();
        ImageView victoryImage = new ImageView(new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/images/bravo.png")));
        victoryImage.setFitWidth(500);
        victoryImage.setFitHeight(250);
        victoryImage.setLayoutX(450);
        victoryImage.setLayoutY(200);
        victoryImage.setOpacity(0);

        FadeTransition fadeIn = new FadeTransition(Duration.seconds(2), victoryImage);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.play();

        gamePane.getChildren().add(victoryImage);

        PauseTransition pause = new PauseTransition(Duration.seconds(8));
        pause.setOnFinished(e -> handleBack());
        pause.play();
    }


    private boolean levelLoseCalled = false;

    private void gameOver() {
        if (levelLoseCalled) return;
        levelLoseCalled = true;
        if (zombieSpawner != null) zombieSpawner.stop();
        currentUser.incrementLosses();
        currentUser.saveProgressToDB();

        playGameOverSound();

        ImageView gameOverImage = new ImageView(new Image(getClass().getResourceAsStream(
                "/org/example/plantsandzombies/images/gameOver.png")));
        gameOverImage.setFitWidth(500);
        gameOverImage.setFitHeight(250);
        gameOverImage.setLayoutX(450);
        gameOverImage.setLayoutY(200);
        gameOverImage.setOpacity(0);

        FadeTransition fadeIn = new FadeTransition(Duration.seconds(2), gameOverImage);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.play();

        gamePane.getChildren().add(gameOverImage);

        PauseTransition pause = new PauseTransition(Duration.seconds(6));
        pause.setOnFinished(e -> handleBack());
        pause.play();
    }

    private void loadUnlockedPlants() {
        System.out.println("Unlocked plants: " + currentUser.getUnlockedPlants());
        plantBar.getChildren().clear();

        if (currentUser.getUnlockedPlants().contains("Peashooter")) {
            addPlantToBar("Peashooter", peashooterImg, 0, 3,10,100);
        }
        if (currentUser.getUnlockedPlants().contains("Sunflower")) {
            addPlantToBar("Sunflower", sunflowerImg, 0,0,0,80);
        }
        if (currentUser.getUnlockedPlants().contains("Repeater")) {
            addPlantToBar("Repeater", repeaterImg, 0,1,20,120);
        }
        if (currentUser.getUnlockedPlants().contains("WallNut")) {
            addPlantToBar("WallNut", wallNutImg, 0,0,0,400);
        }
        if (currentUser.getUnlockedPlants().contains("SnowPea")) {
            addPlantToBar("SnowPea", snowPeaImg, 0,4,5,90);
        }
        if (currentUser.getUnlockedPlants().contains("CherryBomb")) {
            addPlantToBar("CherryBomb", cherryBombImg, 0,0,100,1);
        }
        if ("Night".equalsIgnoreCase(gameMode)) {
            if (currentUser.getUnlockedPlants().contains("PuffShroom")) {
                addPlantToBar("PuffShroom", puffShroomImg, 0,2,5,90);
            }
            if (currentUser.getUnlockedPlants().contains("SunShroom")) {
                addPlantToBar("SunShroom", sunShroomImg, 0,0,0,80);
            }
            if (currentUser.getUnlockedPlants().contains("FumeShroom")) {
                addPlantToBar("FumeShroom", fumeShroomImg, 0,3,15,100);
            }
            if (currentUser.getUnlockedPlants().contains("IceShroom")) {
                addPlantToBar("IceShroom", iceShroomImg, 0,0,0,1);
            }
            if (currentUser.getUnlockedPlants().contains("DoomShroom")) {
                addPlantToBar("DoomShroom", doomShroomImg, 0,0,150,1);
            }
            if (currentUser.getUnlockedPlants().contains("ScaredyShroom")) {
                addPlantToBar("ScaredyShroom", scaredyShroomImg, 0, 2,20,120);
            }
        }


        if (currentUser.getUnlockedPlants().size() >= 4) {
            plantBar.setPrefHeight(110);
            plantBar.setSpacing(20);
        }
    }


    private void spawnWave(int waveNumber) {
        System.out.println("Wave " + waveNumber + " incoming!");
        boolean isFinal = (waveNumber == wavesCount);
        showWaveAnnouncement(isFinal ? "⚠ FINAL WAVE!" : "🚨 Wave " + waveNumber + " Incoming", isFinal);

        for (ImageView brain : brainIcons) {
            brain.setVisible(false);
            brain.setOpacity(0);
        }

        if (waveNumber - 1 < brainIcons.size()) {
            ImageView activeBrain = brainIcons.get(waveNumber - 1);
            activeBrain.setVisible(true);

            FadeTransition ft = new FadeTransition(Duration.seconds(1), activeBrain);
            ft.setFromValue(0);
            ft.setToValue(1);
            ft.setAutoReverse(true);
            ft.setCycleCount(2);
            ft.play();
        }

        playFinalWaveSound();

        for (int i = 0; i < 7 + waveNumber * 2; i++) {
            spawnZombie();
        }
    }

    private void showWaveAnnouncement(String text, boolean isFinal) {
        waveAnnouncementLabel.setText(text);
        waveAnnouncementLabel.setStyle(isFinal ?
                "-fx-font-size: 40px; -fx-text-fill: darkred; -fx-font-weight: bold;" :
                "-fx-font-size: 36px; -fx-text-fill: orange; -fx-font-weight: bold;");
        waveAnnouncementLabel.setOpacity(0);

        FadeTransition fadeIn = new FadeTransition(Duration.seconds(1), waveAnnouncementLabel);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.setAutoReverse(true);
        fadeIn.setCycleCount(2);
        fadeIn.play();

        if (isFinal) {
            playFinalWaveSound();
        }
    }

    private void playWinUser() {
        String soundPath = getClass().getResource("/org/example/plantsandzombies/music/winner.mp3").toString();
        javafx.scene.media.Media media = new javafx.scene.media.Media(soundPath);
        javafx.scene.media.MediaPlayer player = new javafx.scene.media.MediaPlayer(media);
        player.play();
    }

    private void playFinalWaveSound() {
        String soundPath = getClass().getResource("/org/example/plantsandzombies/music/finalWave.mp3").toString();
        javafx.scene.media.Media media = new javafx.scene.media.Media(soundPath);
        javafx.scene.media.MediaPlayer player = new javafx.scene.media.MediaPlayer(media);
        player.play();
    }

    private void playStartZombie() {
        String soundPath = getClass().getResource("/org/example/plantsandzombies/music/comingZombie.mp3").toString();
        javafx.scene.media.Media media = new javafx.scene.media.Media(soundPath);
        javafx.scene.media.MediaPlayer player = new javafx.scene.media.MediaPlayer(media);
        player.play();
    }

    private void updateWaveProgressBar() {
        double percent = (double) spawnedZombies / totalZombiesToSpawn;
        double newWidth = percent * 300;

        double fullWidth = 300;
        double rightX = 0 + fullWidth;

        double newX = rightX - newWidth;

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(0.5),
                        new KeyValue(waveBarFill.prefWidthProperty(), newWidth),
                        new KeyValue(waveBarFill.layoutXProperty(), newX))
        );
        timeline.play();
        zombieIcon.setTranslateX(newX - zombieIcon.getFitWidth() / 2);

        System.out.println("Wave bar RIGHT-TO-LEFT width: " + newWidth + ", X: " + newX);
    }


    private void playGameOverSound() {
        String soundPath = getClass().getResource("/org/example/plantsandzombies/music/gameoverrr.mp3").toString();
        javafx.scene.media.Media media = new javafx.scene.media.Media(soundPath);
        javafx.scene.media.MediaPlayer player = new javafx.scene.media.MediaPlayer(media);
        player.play();
    }

    private void playPengShoot() {
        String soundPath = getClass().getResource("/org/example/plantsandzombies/music/peng.mp3").toString();
        javafx.scene.media.Media media = new javafx.scene.media.Media(soundPath);
        javafx.scene.media.MediaPlayer player = new javafx.scene.media.MediaPlayer(media);
        player.play();
    }

    private void playFumeShoot() {
        String soundPath = getClass().getResource("/org/example/plantsandzombies/music/fume.mp3").toString();
        javafx.scene.media.Media media = new javafx.scene.media.Media(soundPath);
        javafx.scene.media.MediaPlayer player = new javafx.scene.media.MediaPlayer(media);
        player.play();
    }


    private void startCherryBombExplosion(Pane cell, ImageView plantImage) {
        // ابتدا تصویر اصلی را مخفی کنید
        plantImage.setVisible(false);

        // ایجاد تصویر انفجار
        ImageView explosionImage = new ImageView(new Image(getClass().getResourceAsStream(
                "/org/example/plantsandzombies/plants/cherryBomb.gif")));
        explosionImage.setFitWidth(50); // اندازه اولیه کوچک
        explosionImage.setFitHeight(50);
        explosionImage.setLayoutX((cell.getPrefWidth() - 50) / 2);
        explosionImage.setLayoutY((cell.getPrefHeight() - 50) / 2);
        cell.getChildren().add(explosionImage);

        // انیمیشن بزرگ شدن
        ScaleTransition grow = new ScaleTransition(Duration.seconds(0.5), explosionImage);
        grow.setByX(3); // بزرگ شدن در محور X
        grow.setByY(3); // بزرگ شدن در محور Y

        // انیمیشن لرزش
        Timeline shakeTimeline = new Timeline(
                new KeyFrame(Duration.millis(50), new KeyValue(explosionImage.translateXProperty(), 5)),
                new KeyFrame(Duration.millis(100), new KeyValue(explosionImage.translateXProperty(), -5)),
                new KeyFrame(Duration.millis(150), new KeyValue(explosionImage.translateXProperty(), 0))
        );
        shakeTimeline.setCycleCount(4);

        // تاخیر قبل از انفجار نهایی
        PauseTransition delay = new PauseTransition(Duration.seconds(1));
        delay.setOnFinished(e -> {
            // انیمیشن انفجار نهایی
            ImageView finalExplosion = new ImageView(new Image(getClass().getResourceAsStream(
                    "/org/example/plantsandzombies/plants/Boom.gif")));
            finalExplosion.setFitWidth(150);
            finalExplosion.setFitHeight(170);
            finalExplosion.setLayoutX(explosionImage.getLayoutX() - 50);
            finalExplosion.setLayoutY(explosionImage.getLayoutY() - 60);
            cell.getChildren().add(finalExplosion);

            // حذف تصاویر قبلی
            cell.getChildren().remove(plantImage);
            cell.getChildren().remove(explosionImage);

            // نابود کردن زامبی‌ها در محدوده
            destroyZombiesInRange(cell);
            playExplosionSound();

            // حذف انیمیشن انفجار بعد از 1 ثانیه
            PauseTransition removeExplosion = new PauseTransition(Duration.seconds(1));
            removeExplosion.setOnFinished(ev -> cell.getChildren().remove(finalExplosion));
            removeExplosion.play();
        });

        // اجرای دنباله انیمیشن‌ها
        grow.setOnFinished(e -> shakeTimeline.play());
        shakeTimeline.setOnFinished(e -> delay.play());
        grow.play();
    }

    private void destroyZombiesInRange(Pane cell) {
        Bounds cellBounds = cell.localToScene(cell.getBoundsInLocal());
        double centerX = cellBounds.getMinX() + cellBounds.getWidth() / 2;
        double centerY = cellBounds.getMinY() + cellBounds.getHeight() / 2;

        double explosionRadius = 200;

        for (Zombie zombie : new ArrayList<>(zombies)) {
            Bounds zombieBounds = zombie.localToScene(zombie.getBoundsInLocal());
            double zombieX = zombieBounds.getMinX() + zombieBounds.getWidth() / 2;
            double zombieY = zombieBounds.getMinY() + zombieBounds.getHeight() / 2;

            double distance = Math.sqrt(Math.pow(zombieX - centerX, 2) + Math.pow(zombieY - centerY, 2));

            if (distance <= explosionRadius) {
                showCherryBombDeath(zombie);
            }
        }
    }

    private void showCherryBombDeath(Zombie z) {
        Image charredZombie = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/deadZombie.gif"));
        z.setImage(charredZombie);
        z.setFitWidth(190);
        z.setFitHeight(120);

        FadeTransition fadeOut = new FadeTransition(Duration.seconds(1), z);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> {
            gamePane.getChildren().remove(z);
            zombies.remove(z);
            killedZombies++;
            if (killedZombies >= totalZombiesToSpawn) {
                levelWon();
            }
        });
        fadeOut.play();
    }

    private void playExplosionSound() {
        String soundPath = getClass().getResource("/org/example/plantsandzombies/music/bomb.mp3").toString();
        javafx.scene.media.Media media = new javafx.scene.media.Media(soundPath);
        javafx.scene.media.MediaPlayer player = new javafx.scene.media.MediaPlayer(media);
        player.play();
    }

    private void startDoomShroomExplosion(Pane cell, ImageView plantImage) {
        // 1. ایجاد انیمیشن لرزش بدون تغییر اندازه
        Timeline shakeTimeline = new Timeline(
                new KeyFrame(Duration.millis(50), new KeyValue(plantImage.translateXProperty(), 5)),
                new KeyFrame(Duration.millis(100), new KeyValue(plantImage.translateXProperty(), -5)),
                new KeyFrame(Duration.millis(150), new KeyValue(plantImage.translateXProperty(), 0))
        );
        shakeTimeline.setCycleCount(4); // 4 بار تکرار شود

        // 2. پس از اتمام لرزش، انفجار اتفاق بیفتد
        shakeTimeline.setOnFinished(e -> {
            // ایجاد تصویر انفجار
            ImageView explosion = new ImageView(new Image(getClass().getResourceAsStream(
                    "/org/example/plantsandzombies/plants/doomShroom.gif")));
            explosion.setFitWidth(120);
            explosion.setFitHeight(120);
            explosion.setLayoutX(plantImage.getLayoutX() - 20);
            explosion.setLayoutY(plantImage.getLayoutY() - 20);

            // حذف گیاه اصلی و اضافه کردن انفجار
            cell.getChildren().remove(plantImage);
            cell.getChildren().add(explosion);

            // تأثیرات انفجار
            destroyZombiesInLargeRange(cell);
            playDoomShroomSound();

            // حذف تصویر انفجار پس از 1 ثانیه
            PauseTransition removeExplosion = new PauseTransition(Duration.seconds(0.5));
            removeExplosion.setOnFinished(ev -> cell.getChildren().remove(explosion));
            removeExplosion.play();
            createCrater(cell);
        });

        // 3. شروع انیمیشن لرزش
        shakeTimeline.play();
    }

    private void destroyZombiesInLargeRange(Pane cell) {
        Bounds cellBounds = cell.localToScene(cell.getBoundsInLocal());
        double centerX = cellBounds.getMinX() + cellBounds.getWidth() / 2;
        double centerY = cellBounds.getMinY() + cellBounds.getHeight() / 2;

        double explosionRadius = 400; // محدوده بزرگتر از Cherry Bomb

        for (Zombie zombie : new ArrayList<>(zombies)) {
            Bounds zombieBounds = zombie.localToScene(zombie.getBoundsInLocal());
            double zombieX = zombieBounds.getMinX() + zombieBounds.getWidth() / 2;
            double zombieY = zombieBounds.getMinY() + zombieBounds.getHeight() / 2;

            double distance = Math.sqrt(Math.pow(zombieX - centerX, 2) + Math.pow(zombieY - centerY, 2));

            if (distance <= explosionRadius) {
                showDoomShroomDeath(zombie);
            }
        }
    }

    private void showDoomShroomDeath(Zombie z) {
        Image charredZombie = new Image(getClass().getResourceAsStream(
                "/org/example/plantsandzombies/zombies/deadZombie.gif"));
        z.setImage(charredZombie);
        z.setFitWidth(190);
        z.setFitHeight(120);

        FadeTransition fadeOut = new FadeTransition(Duration.seconds(1), z);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> {
            gamePane.getChildren().remove(z);
            zombies.remove(z);
            killedZombies++;
            if (killedZombies >= totalZombiesToSpawn) {
                levelWon();
            }
        });
        fadeOut.play();
    }

    private void createCrater(Pane cell) {
        // ایجاد لکه قهوه‌ای روی زمین
        ImageView crater = new ImageView(new Image(getClass().getResourceAsStream(
                "/org/example/plantsandzombies/images/creater.png")));
        crater.setFitWidth(130);
        crater.setFitHeight(110);
        crater.setLayoutX(0);
        crater.setLayoutY(0);

        // غیرفعال کردن سلول برای کاشت گیاه جدید
        cell.setDisable(true);
        cell.getChildren().add(crater);

        // پس از 15 ثانیه، لکه محو می‌شود و سلول دوباره فعال می‌شود
        PauseTransition reactivateCell = new PauseTransition(Duration.seconds(15));
        reactivateCell.setOnFinished(e -> {
            FadeTransition fadeOut = new FadeTransition(Duration.seconds(2), crater);
            fadeOut.setFromValue(1.0);
            fadeOut.setToValue(0.0);
            fadeOut.setOnFinished(ev -> {
                cell.getChildren().remove(crater);
                cell.setDisable(false);
            });
            fadeOut.play();
        });
        reactivateCell.play();
    }

    private void playDoomShroomSound() {
        String soundPath = getClass().getResource("/org/example/plantsandzombies/music/doom.mp3").toString();
        javafx.scene.media.Media media = new javafx.scene.media.Media(soundPath);
        javafx.scene.media.MediaPlayer player = new javafx.scene.media.MediaPlayer(media);
        player.play();
    }
}

