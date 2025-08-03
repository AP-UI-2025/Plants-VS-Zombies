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
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.example.plantsandzombies.Model.*;
import org.example.plantsandzombies.Model.Shoot.*;
import org.example.plantsandzombies.Model.Zombie.*;

import java.util.*;
import java.io.IOException;

public class GameController {

    @FXML
    public StackPane waveBarStack;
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
    @FXML
    private Label stageLabel;
    @FXML
    private Label wavesRemainingLabel;


    private Image repeaterImg, repeaterGif;
    private Image wallNutImg, wallNutGif, wallNutDamaged1, wallNutDamaged2;
    private Image snowPeaImg, snowPeaGif;
    private Image cherryBombImg, cherryBombGif;
    private Image puffShroomImg, puffShroomGif;
    private Image sunShroomImg, sunShroomGif, sunShroomBigGif;
    private Image fumeShroomImg, fumeShroomGif;
    private Image iceShroomImg, iceShroomGif;
    private Image doomShroomImg, doomShroomGif;
    private Image scaredyShroomImg, scaredyShroomGif;
    private Image scaredyShroomScaredGif;
    private Image hypnoShroomImg, hypnoShroomGif;
    private Image lilyPadImg, lilyPadGif;
    private Image planternImg, planternGif;
    private Image chomperImg, chomperGif, chomperAttack, chomperEat;
    private Image JalapenoImg, JalapenoGif, JalapenoFireGif;
    private Image starFruitImg, starFruitGif;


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
    private int waveCount = 1;
    private int currentWave = 0;
    private int zombiesInCurrentWave = 0;
    private int zombiesSpawnedInWave = 0;
    private boolean initialZombiesSpawned = false;
    private Timeline initialZombieSpawner;
    private final List<MediaPlayer> activeMediaPlayers = new ArrayList<>();

    private Pane fogLayer;
    Pane fogPane = new Pane();


    @FXML
    private void initialize() {
        if (gameMode == null) {
            System.err.println("Warning: gameMode is null! Using default 'Day' mode");
            gameMode = "Day";
        }
        updateStageAndWaveLabels();


        System.out.println(stageNumber);
        if (stageNumber == 3 && gameMode.equals("Day")) {
            currentUser.unlockPlant("PuffShroom");
            currentUser.unlockPlant("SunShroom");
        }
        if (stageNumber == 3 && gameMode.equals("Night")) {
            currentUser.unlockPlant("Plantern");
        }

        if (gameMode.equals("Fog")) {
            createFogOverlay();
        }
        sunCounter.setText("     🌞50");
        gameGrid.setStyle("-fx-background-color: transparent;");
        backgroundImage.fitWidthProperty().bind(gameRoot.widthProperty());
        backgroundImage.fitHeightProperty().bind(gameRoot.heightProperty());
        fogLayer = new Pane();
        fogLayer.setStyle("-fx-background-color: rgba(0, 0, 0, 0.7);");
        fogLayer.setMouseTransparent(true); // اجازه می‌دهد کلیک‌ها از آن عبور کنند
        gamePane.getChildren().add(fogLayer);

        wallNutDamaged1 = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/Wallnut_cracked1.gif"));
        wallNutDamaged2 = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/Wallnut_cracked2.gif"));

        chomperAttack = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/ChomperAttack.gif"));
        chomperEat = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/ChomperDigest.gif"));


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

        planternImg = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plantscard/Plantern.png"));
        planternGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/Plantern.gif"));

        chomperImg = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plantscard/Chomper.png"));
        chomperGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/Chomper.gif"));

        hypnoShroomImg = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plantscard/HypnoShroom.png"));
        hypnoShroomGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/HypnoShroom.gif"));

        lilyPadImg = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plantscard/LilyPad.png"));
        lilyPadGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/LilyPad.gif"));

        JalapenoImg = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plantscard/Jalapeno.png"));
        JalapenoGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/Jalapeno.gif"));
        JalapenoFireGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/JalapenoAttack.gif"));

        starFruitImg = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plantscard/Starfruit.png"));
        starFruitGif = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/plants/Starfruit.gif"));

        setBackgroundBasedOnMode();
        initGrid();
        initLawnMowers();
        startSunDrops();
        spawnInitialZombies();
        PauseTransition waveStarter = new PauseTransition(Duration.seconds(50));
        waveStarter.setOnFinished(_ -> {
            initialZombiesSpawned = true;
            startNextWave();
        });
        waveStarter.play();

        PauseTransition initialZombies = new PauseTransition(Duration.seconds(10));
        initialZombies.setOnFinished(_ -> {
            for (int i = 0; i < 1 + new Random().nextInt(2); i++) {
                PauseTransition delay = new PauseTransition(Duration.seconds(i * 2));
                delay.setOnFinished(_ -> spawnSingleZombie());
                delay.play();
            }
        });
        initialZombies.play();

        zombieSpawner = new Timeline(
                new KeyFrame(Duration.seconds(10), _ -> {
                    if (currentWave > 0 && zombiesSpawnedInWave < zombiesInCurrentWave) {
                        spawnZombieBatch();
                    }
                }
                ));
        zombieSpawner.setCycleCount(Timeline.INDEFINITE);
        zombieSpawner.play();
        startZombieSpawner();


        List<ImageView> brainIcons = List.of(brainIcon1, brainIcon2, brainIcon3);
        for (ImageView brain : brainIcons) {
            brain.setImage(new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/images/brain.png")));
        }
        zombieIcon = new ImageView(new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/images/waveZombie.png")));
        zombieIcon.setFitWidth(38);
        zombieIcon.setFitHeight(30);
        zombieIcon.setLayoutX(1487);
        zombieIcon.setLayoutY(114);
        gamePane.getChildren().add(zombieIcon);
        brainIcon1.setImage(new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/images/brain.png")));
        brainIcon2.setImage(new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/images/brain.png")));
        brainIcon3.setImage(new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/images/brain.png")));

    }

    private void createFogOverlay() {
        fogPane.setMouseTransparent(true);

        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 10; col++) {
                if (col == 0 || col == 1 || col == 2 || col == 3)
                    continue;
                ImageView fogCell = new ImageView(
                        new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/images/fog00.png"))
                );
                fogCell.setFitWidth(250);
                fogCell.setFitHeight(250);

                fogCell.setLayoutX(col * 120);
                fogCell.setLayoutY(100 + row * 120);

                fogPane.getChildren().add(fogCell);
            }
        }

        gamePane.getChildren().add(fogPane);
    }

    private void spawnZombieBatch() {
        if (zombiesSpawnedInWave >= zombiesInCurrentWave) {
            return;
        }

        int batchSize = 2 + currentWave;

        for (int i = 0; i < batchSize && zombiesSpawnedInWave < zombiesInCurrentWave; i++) {
            spawnSingleZombie();
            zombiesSpawnedInWave++;
            spawnedZombies++;
        }

        updateWaveProgressBar();

        if (zombiesSpawnedInWave >= zombiesInCurrentWave) {
            if (currentWave < waveCount) {
                PauseTransition waveDelay = new PauseTransition(Duration.seconds(30));
                waveDelay.setOnFinished(_ -> startNextWave());
                waveDelay.play();
            }
        }
    }

    private void spawnInitialZombies() {
        initialZombieSpawner = new Timeline(
                new KeyFrame(Duration.seconds(10), _ -> {
                    if (spawnedZombies < 5) {
                        spawnSingleInitialZombie();
                    } else {
                        initialZombieSpawner.stop();
                    }
                })
        );
        initialZombieSpawner.setCycleCount(Timeline.INDEFINITE);
        initialZombieSpawner.play();
    }

    private void spawnSingleInitialZombie() {
        if (spawnedZombies >= 5) return;

        int row = new Random().nextInt(5);
        Image zombieImage = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/Zombie.gif"));
        Zombie zombie = new SimpleZombie(zombieImage);

        zombie.setLayoutY(60 + row * 120);
        zombie.setLayoutX(1100);
        gamePane.getChildren().add(zombie);
        zombie.toFront();
        zombies.add(zombie);
        moveZombie(zombie);

        spawnedZombies++;

        if (spawnedZombies == 1) {
            playStartZombie();
        }
    }

    private void spawnSingleZombie() {
        int row = new Random().nextInt(5);
        if (gameMode.equals("Pool") && (row == 2 || row == 3)) {
            spawnWaterZombie(row);
            return;
        }
        Image zombieImage;
        Zombie zombie;

        double rand = Math.random();
        if (rand < 0.2) {
            zombieImage = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/Zombie.gif"));
            zombie = new SimpleZombie(zombieImage);
        } else if (rand < 0.6) {
            zombieImage = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/flagzombie.gif"));
            zombie = new FlagZombie(zombieImage);
        } else if (rand < 0.7) {
            zombieImage = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/ConeheadZombie.gif"));
            zombie = new ConeheadZombie(zombieImage);
        } else if (rand < 0.9) {
            zombieImage = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/ScreenDoorZombie.gif"));
            zombie = new ScreenDoorZombie(zombieImage);
        } else {
            zombieImage = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/Die5.gif"));
            zombie = new NewsPaperZombie(zombieImage);
        }

        if (zombie != null) {
            if ((row == 2 || row == 3) && gameMode.equals("Pool")) {
                return;
            }
            zombie.setLayoutY(row * 120 + 60);
            zombie.setLayoutX(1100);
            gamePane.getChildren().add(zombie);
            zombie.toFront();
            zombies.add(zombie);
            moveZombie(zombie);
        }
    }

    private void spawnWaterZombie(int row) {
        if (!gameMode.equals("Pool") || !(row == 2 || row == 3)) return;

        Image zombieImage;
        Zombie zombie;
        double rand = Math.random();

        if (rand < 0.5) {
            zombieImage = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/Snorkel.gif"));
            zombie = new SnorkelZombie(zombieImage);
        } else {
            zombieImage = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/Walk2dolphin.gif"));
            zombie = new DolphinRiderZombie(zombieImage);
        }
        zombie.setLayoutY(row * 120 - 30);
        zombie.setLayoutX(1100);

        gamePane.getChildren().add(zombie);
        zombie.toFront();
        zombies.add(zombie);
        moveZombie(zombie);
    }

    public void manualInitialize() {
        initialize();
    }

    private void setBackgroundBasedOnMode() {
        try {
            String imagePath;
            if (gameMode.equals("Night")) {
                imagePath = "/org/example/plantsandzombies/images/night.jpg";
            } else if (gameMode.equals("Fog")) {
                imagePath = "/org/example/plantsandzombies/images/night.jpg";
            } else if (gameMode.equals("Pool")) {
                imagePath = "/org/example/plantsandzombies/images/day.jpg";
            } else {
                imagePath = "/org/example/plantsandzombies/images/day.jpg";
            }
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
        initGrid();


        if (zombieSpawner == null) {
            initialize();
        }
    }

    public void setLevel(int stage) {
        this.stageNumber = stage;
        this.waveCount = Math.min(3, stageNumber);
        updateStageAndWaveLabels();

        this.totalZombiesToSpawn = 0;
        for (int wave = 1; wave <= waveCount; wave++) {
            this.totalZombiesToSpawn += 7 + wave * 3; // تعداد زامبی‌ها در هر موج
        }

        System.out.println("Total zombies to spawn: " + totalZombiesToSpawn);
    }

    public void setUser(User user) {
        this.currentUser = user;
        this.currentUser.loadUserDataFromDB();
        loadUnlockedPlants();
        updateSunCounter();
        currentUser.saveProgressToDB();
    }

    private void initLawnMowers() {
        for (int i = 0; i < 5; i++) {
            LawnMower mower = new LawnMower(this);
            mower.setLayoutX(30);
            mower.setLayoutY(170 + i * 120);
            gamePane.getChildren().add(mower);
            lawnMowers.add(mower);
        }
    }

    private void addPlantToBar(String name, Image icon, int cost, double attackSpeed, int attackPower, int health) {
        ImageView imgView = new ImageView(icon);
        imgView.setFitWidth(80);
        imgView.setFitHeight(70);

        Label costLabel = new Label("☀" + cost);
        costLabel.setStyle("-fx-text-fill: yellow; -fx-font-weight: bold;");
        VBox box = new VBox(imgView, costLabel);

        box.setSpacing(5);
        box.setStyle("-fx-alignment: center; -fx-border-color: transparent; -fx-border-width: 3; -fx-border-radius: 10;");

        box.setOnMouseClicked(_ -> {
            selectedPlant = new PlantChoice(name, icon, cost, attackSpeed, attackPower, health);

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
        boolean isPoolMode = "Pool".equalsIgnoreCase(gameMode);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                Pane cell = new Pane();
                String color;

                if (isPoolMode && (i == 2 || i == 3)) {
                    ImageView water = new ImageView(
                            new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/images/water.gif"))
                    );
                    water.setFitWidth(130);
                    water.setFitHeight(130);
                    cell.getChildren().add(water);
                    water.toBack();
                    gameGrid.toBack();
                } else {
                    if (isNightMode || isPoolMode) {
                        color = (i + j) % 2 == 0 ? "#2d4a2d" : "green";
                    } else {
                        color = (i + j) % 2 == 0 ? "green" : "#006400";
                    }
                    cell.setStyle("-fx-background-color: " + color + "; -fx-border-color: #567d46;");
                }

                cell.setPrefSize(120, 120);
                cell.setOnMouseClicked(_ -> handleCellClick(cell));

                gameGrid.add(cell, j, i);
            }
        }
    }

    private void showCannotPlantAlert(String message) {
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(
                javafx.scene.control.Alert.AlertType.INFORMATION);
        alert.setTitle("Cannot plant here");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void handleCellClick(Pane cell) {
        if (selectedPlant == null) return;

        Integer row = GridPane.getRowIndex(cell);
        if (row == null) row = 0;
        boolean isWaterCell = gameMode.equals("Pool") && (row == 2 || row == 3);

        // 1. بررسی وجود LilyPad
        Pane lilyPadContainer = null;
        for (Node node : cell.getChildren()) {
            if (node instanceof Pane container) {
                for (Node child : container.getChildren()) {
                    if (child instanceof ImageView imgView &&
                            imgView.getImage().equals(lilyPadGif)) {
                        lilyPadContainer = container;
                        break;
                    }
                }
            }
        }

        // 2. بررسی شرایط کاشت
        if (isWaterCell && !selectedPlant.getName().equals("LilyPad") && lilyPadContainer == null) {
            showCannotPlantAlert("You must plant a LilyPad first on water!");
            return;
        }

        if (selectedPlant.getName().equals("LilyPad") && !isWaterCell) {
            showCannotPlantAlert("LilyPad can only be planted on water!");
            return;
        }

        if (!cell.getChildren().isEmpty() && !selectedPlant.getName().equals("LilyPad") && lilyPadContainer == null) {
            return;
        }

        // 3. کاشت گیاه
        if (currentSun < selectedPlant.getCost()) {
            showAlert("Not enough Sun", "Collect more sun honey:)");
            return;
        }

        ImageView plantImage = createPlantImage(selectedPlant.getName(), cell);
        if (plantImage == null) return;

        if (lilyPadContainer != null) {
            // کاشت روی LilyPad موجود
            plantImage.setLayoutX((lilyPadContainer.getWidth() - plantImage.getFitWidth()) / 2);
            plantImage.setLayoutY((lilyPadContainer.getHeight() - plantImage.getFitHeight()) / 2 - 25);
            lilyPadContainer.getChildren().add(plantImage);
        } else if (selectedPlant.getName().equals("LilyPad")) {
            // ایجاد LilyPad جدید
            Pane lilyPadPane = new Pane();
            plantImage.setLayoutX((cell.getWidth() - plantImage.getFitWidth()) / 2);
            plantImage.setLayoutY((cell.getHeight() - plantImage.getFitHeight()) / 2);
            lilyPadPane.getChildren().add(plantImage);
            cell.getChildren().add(lilyPadPane);
        } else {
            // کاشت عادی
            cell.getChildren().add(plantImage);
        }

        currentSun -= selectedPlant.getCost();
        updateSunCounter();
    }


    private ImageView createPlantImage(String plantName, Pane cell) {
        ImageView plantImage;
        switch (plantName) {
            case "Peashooter":
                plantImage = new ImageView(peashooterGif);
                plantImage.setFitHeight(100);
                plantImage.setFitWidth(100);
                startShooting(cell);
                break;

            case "Sunflower":
                plantImage = new ImageView(sunflowerGif);
                plantImage.setFitHeight(100);
                plantImage.setFitWidth(100);
                startSunProduction(cell);
                break;

            case "Repeater":
                plantImage = new ImageView(repeaterGif);
                plantImage.setFitHeight(100);
                plantImage.setFitWidth(100);
                startShootingRepeater(cell);
                break;

            case "WallNut":
                plantImage = new ImageView(wallNutGif);
                plantImage.setFitHeight(90);
                plantImage.setFitWidth(90);
                plantImage.setUserData(selectedPlant.getHealth());
                break;

            case "SnowPea":
                plantImage = new ImageView(snowPeaGif);
                plantImage.setFitHeight(98);
                plantImage.setFitWidth(98);
                startShootingSnow(cell);
                break;

            case "CherryBomb":
                plantImage = new ImageView(cherryBombGif);
                plantImage.setFitHeight(80);
                plantImage.setFitWidth(80);
                startCherryBombExplosion(cell, plantImage);
                break;

            case "PuffShroom":
                plantImage = new ImageView(puffShroomGif);
                plantImage.setFitHeight(90);
                plantImage.setFitWidth(60);
                startPuffShooting(cell);
                break;

            case "SunShroom":
                ImageView sunShroomImage = new ImageView(sunShroomGif);  // متغیر نهایی
                sunShroomImage.setFitHeight(60);
                sunShroomImage.setFitWidth(57);
                startSunShroom(cell);

                PauseTransition growDelay = new PauseTransition(Duration.seconds(30));
                growDelay.setOnFinished(_ -> {
                    sunShroomImage.setImage(sunShroomGif);
                    sunShroomImage.setFitHeight(65);
                    sunShroomImage.setFitWidth(60);
                    cell.getProperties().put("isBigShroom", true);

                    ScaleTransition grow = new ScaleTransition(Duration.seconds(1), sunShroomImage);
                    grow.setFromX(1);
                    grow.setFromY(1);
                    grow.setToX(1.5);
                    grow.setToY(1.5);
                    grow.play();
                });
                growDelay.play();
                plantImage = sunShroomImage;
                break;

            case "FumeShroom":
                plantImage = new ImageView(fumeShroomGif);
                plantImage.setFitHeight(110);
                plantImage.setFitWidth(100);
                startFumeShooting(cell);
                break;

            case "IceShroom":
                plantImage = new ImageView(iceShroomGif);
                plantImage.setFitHeight(90);
                plantImage.setFitWidth(90);
                freezeAllZombies(cell, plantImage);
                break;

            case "DoomShroom":
                plantImage = new ImageView(doomShroomGif);
                plantImage.setFitHeight(90);
                plantImage.setFitWidth(90);
                startDoomShroomExplosion(cell, plantImage);
                break;

            case "ScaredyShroom":
                plantImage = new ImageView(scaredyShroomGif);
                plantImage.setFitHeight(110);
                plantImage.setFitWidth(90);
                startScaredyShooting(cell);
                checkScaredyShroomFear(cell, plantImage);
                break;

            case "Plantern":
                plantImage = new ImageView(planternGif);
                plantImage.setFitHeight(100);
                plantImage.setFitWidth(100);
                clearFogAroundCell(cell);
                break;

            case "Chomper":
                plantImage = new ImageView(chomperGif);
                plantImage.setFitHeight(140);
                plantImage.setFitWidth(150);
                startChomperEating(cell);
                break;

            case "HypnoShroom":
                plantImage = new ImageView(hypnoShroomGif);
                plantImage.setFitHeight(90);
                plantImage.setFitWidth(90);
                startHypnotizing(cell, plantImage);
                break;

            case "LilyPad":
                plantImage = new ImageView(lilyPadGif);
                plantImage.setFitHeight(90);
                plantImage.setFitWidth(90);
                plantImage.setUserData(selectedPlant.getHealth());

                // افکت موج برای LilyPad
                Timeline waveEffect = new Timeline(
                        new KeyFrame(Duration.seconds(0), new KeyValue(plantImage.scaleYProperty(), 1)),
                        new KeyFrame(Duration.seconds(0.5), new KeyValue(plantImage.scaleYProperty(), 0.95)),
                        new KeyFrame(Duration.seconds(1), new KeyValue(plantImage.scaleYProperty(), 1))
                );
                waveEffect.setCycleCount(Timeline.INDEFINITE);
                waveEffect.play();
                plantImage.getProperties().put("waveEffect", waveEffect);
                break;
            case "Jalapeno":
                plantImage = new ImageView(JalapenoGif);
                plantImage.setFitHeight(90);
                plantImage.setFitWidth(90);
                startJalapenoExplosion(cell, plantImage);
                break;
            case "StarFruit":
                plantImage = new ImageView(starFruitGif);
                plantImage.setFitHeight(90);
                plantImage.setFitWidth(90);
                startStarFruitShooting(cell);
                break;

            default:
                return new ImageView(selectedPlant.getIcon());

        }
        return plantImage;
    }

    private void positionPlantOnCell(ImageView plantImage, Pane cell, boolean isWaterCell) {
        double centerX = (cell.getWidth() - plantImage.getFitWidth()) / 2;
        double centerY = (cell.getHeight() - plantImage.getFitHeight()) / 2;

        plantImage.setLayoutX(centerX);
        plantImage.setLayoutY(centerY);

        // تنظیمات اضافی برای گیاهان روی آب
        if (isWaterCell) {
            plantImage.setLayoutY(centerY - 15);
        }
    }

    private void adjustPlantOnLilyPad(ImageView plantImage, Pane cell) {
        // پیدا کردن LilyPad در سلول
        Optional<Node> lilyPad = cell.getChildren().stream()
                .filter(node -> node instanceof ImageView &&
                        ((ImageView) node).getImage().equals(lilyPadGif))
                .findFirst();

        if (lilyPad.isPresent()) {
            // تنظیم موقعیت گیاه نسبت به LilyPad
            plantImage.setLayoutY(plantImage.getLayoutY() - 25); // بالاتر از LilyPad
            plantImage.toFront(); // گیاه باید بالای LilyPad باشد

            // تنظیم شفافیت برای گیاهان روی آب
            plantImage.setOpacity(0.95);

            // تنظیم سایه برای ایجاد عمق
            DropShadow shadow = new DropShadow();
            shadow.setRadius(5);
            shadow.setOffsetY(3);
            plantImage.setEffect(shadow);
        }
    }


    private void showAlert(String title, String message) {
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(
                javafx.scene.control.Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void freezeAllZombies(Pane cell, ImageView plantImage) {
        ScaleTransition explode = new ScaleTransition(Duration.seconds(1), plantImage);
        explode.setByX(0.25);
        explode.setByY(0.25);
        explode.setOnFinished(_ -> {
            freezeAllZombies();

            PauseTransition removePlant = new PauseTransition(Duration.seconds(1));
            removePlant.setOnFinished(_ -> cell.getChildren().remove(plantImage));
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
        unfreeze.setOnFinished(_ -> {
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
                new KeyFrame(Duration.seconds(15), _ -> {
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
        hide.setOnFinished(_ -> gamePane.getChildren().remove(sun));
        hide.play();

        sun.setOnMouseClicked(_ -> {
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

            stopAllSounds();

            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void stopAllGameProcesses() {
        if (zombieSpawner != null) {
            zombieSpawner.stop();
        }

        if (initialZombieSpawner != null) {
            initialZombieSpawner.stop();
        }

        for (Zombie zombie : zombies) {
            Node zombieNode = zombie;
            Timeline timeline = (Timeline) zombieNode.getProperties().get("movementTimeline");
            if (timeline != null) {
                timeline.stop();
            }
        }

        for (Node node : gameGrid.getChildren()) {
            if (node instanceof Pane pane) {
                for (Node child : pane.getChildren()) {
                    if (child.getProperties().containsKey("shootingTimeline")) {
                        Timeline timeline = (Timeline) child.getProperties().get("shootingTimeline");
                        if (timeline != null) {
                            timeline.stop();
                        }
                    }
                }
            }
        }

        // توقف تولید خورشید
        for (Node node : gamePane.getChildren()) {
            if (node.getProperties().containsKey("sunProductionTimeline")) {
                Timeline timeline = (Timeline) node.getProperties().get("sunProductionTimeline");
                if (timeline != null) {
                    timeline.stop();
                }
            }
        }

        // توقف افتادن خورشیدها
        for (Node node : gamePane.getChildren()) {
            if (node instanceof ImageView && node.getProperties().containsKey("sunTransition")) {
                TranslateTransition transition = (TranslateTransition) node.getProperties().get("sunTransition");
                if (transition != null) {
                    transition.stop();
                }
            }
        }

        // توقف چک‌کننده ترس ScaredyShroom
        for (Node node : gameGrid.getChildren()) {
            if (node instanceof Pane pane) {
                for (Node child : pane.getChildren()) {
                    if (child.getProperties().containsKey("fearCheckerTimeline")) {
                        Timeline timeline = (Timeline) child.getProperties().get("fearCheckerTimeline");
                        if (timeline != null) {
                            timeline.stop();
                        }
                    }
                }
            }
        }
    }

    private void stopAllSounds() {
        for (MediaPlayer player : activeMediaPlayers) {
            player.stop();
        }
        HomeController.mediaPlayer.stop();
        activeMediaPlayers.clear();
    }

    //برای گل افتابگردان
    private void startSunProduction(Pane cell) {
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(15), _ -> {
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
            hide.setOnFinished(_ -> cell.getChildren().remove(sun));
            hide.play();

            sun.setOnMouseClicked(_ -> {

                currentSun += 25;
                updateSunCounter();
                cell.getChildren().remove(sun);
                hide.stop();
            });
        }));
        timeline.setCycleCount(25);
        timeline.play();
    }

    //برای گیاه قارچ
    private void startSunShroom(Pane cell) {
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(10), _ -> {
            boolean isBig = cell.getProperties().containsKey("isBigShroom");

            // تنظیم سایز خورشید بر اساس وضعیت گیاه
            double sunSize = isBig ? 90 : 65; // اگر بزرگ شده، خورشید بزرگتر
            int sunAmount = isBig ? 25 : 15;
            ImageView sun = new ImageView(new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/images/sun.gif")));
            sun.setFitWidth(sunSize);
            sun.setFitHeight(sunSize);


            sun.setLayoutX((cell.getPrefWidth() - sun.getFitWidth()) / 2);
            sun.setLayoutY((cell.getPrefHeight() - sun.getFitHeight()) / 2 - 20);

            cell.getChildren().add(sun);

            TranslateTransition transition = new TranslateTransition(Duration.seconds(2), sun);
            transition.setByY(55);
            transition.play();

            PauseTransition hide = new PauseTransition(Duration.seconds(20));
            hide.setOnFinished(_ -> cell.getChildren().remove(sun));
            hide.play();

            sun.setOnMouseClicked(_ -> {

                currentSun += sunAmount;
                updateSunCounter();
                cell.getChildren().remove(sun);
                hide.stop();
            });
        }));
        timeline.setCycleCount(15);
        timeline.play();
    }

    private void startZombieSpawner() {
        System.out.println("Starting zombie spawner");
        zombieSpawner = new Timeline(new KeyFrame(Duration.seconds(8), _ -> {
            if (spawnedZombies < totalZombiesToSpawn) {
                spawnZombie();

                int nextDelay = 1 + new Random().nextInt(6);
                zombieSpawner.getKeyFrames().setAll(
                        new KeyFrame(Duration.seconds(nextDelay), this::spawnZombieWrapper)
                );
            }
        }));
        zombieSpawner.setCycleCount(Timeline.INDEFINITE);
        zombieSpawner.play();
    }

    private void spawnZombieWrapper(javafx.event.ActionEvent e) {
        spawnZombie();
    }

    int sum = 0;

    private void spawnZombie() {

        if (currentWave == 0) {
            startNextWave();
            return;
        }
        if (zombiesSpawnedInWave >= zombiesInCurrentWave) {
            return;
        }

        System.out.println("Attempting to spawn zombie " + (spawnedZombies + 1) + "/" + totalZombiesToSpawn);
        if (spawnedZombies >= totalZombiesToSpawn) {
            System.out.println("Max zombies reached, not spawning more");
            return;
        }
        if (sum == 0) {
            playStartZombie();
            sum++;
        }
        spawnedZombies++;
        updateWaveProgressBar();

        // حمله گروهی - تعداد زامبی‌های همزمان
        int batchSize = 2 + (currentWave - 1); //
        for (int i = 0; i < batchSize && zombiesSpawnedInWave < zombiesInCurrentWave; i++) {
            spawnedZombies++;
            zombiesSpawnedInWave++;

            int row = new Random().nextInt(5);
            Image zombieImage;
            Zombie zombie;

            double rand = Math.random();
            if (rand < 0.5) {
                zombieImage = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/Zombie.gif"));
                zombie = new SimpleZombie(zombieImage);
            } else if (rand < 0.75) {
                zombieImage = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/flagzombie.gif"));
                zombie = new FlagZombie(zombieImage);
            } else if (rand < 0.9) {
                zombieImage = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/ConeheadZombie.gif"));
                zombie = new ConeheadZombie(zombieImage);
            } else if (rand < 0.8) {
                zombieImage = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/ScreenDoorZombie.gif"));
                zombie = new ScreenDoorZombie(zombieImage);
            } else {
                zombieImage = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/zombies/Die5.gif"));
                zombie = new NewsPaperZombie(zombieImage);
            }

            if (zombie != null) {
                zombie.setLayoutY(60 + row * 120);
                zombie.setLayoutX(1100);
                System.out.println("Zombie position - X: " + zombie.getLayoutX() + ", Y: " + zombie.getLayoutY());

                gamePane.getChildren().add(zombie);
                zombie.toFront();
                zombies.add(zombie);
                moveZombie(zombie);
            }
        }

        updateWaveProgressBar();

        // اگر تمام زامبی‌های این موج ایجاد شده‌اند و موج بعدی وجود دارد
        if (zombiesSpawnedInWave >= zombiesInCurrentWave && currentWave < waveCount) {
            PauseTransition waveDelay = new PauseTransition(Duration.seconds(10));
            waveDelay.setOnFinished(_ -> startNextWave());
            waveDelay.play();
        }
    }


    private void startNextWave() {
        if (!initialZombiesSpawned) return;
        updateStageAndWaveLabels();
        currentWave++;
        zombiesInCurrentWave = 7 + currentWave * 3;
        zombiesSpawnedInWave = 0;

        // نمایش اعلان موج
        if (currentWave == stageNumber && !finalWaveSoundPlayed) {
            playFinalWaveSound();
            finalWaveSoundPlayed = true;
            showWaveAnnouncement("FINAL WAVE!");
        } else
            showWaveAnnouncement("WAVE " + currentWave + " STARTING!");

        Timeline waveSpawner = new Timeline(
                new KeyFrame(Duration.seconds(2), _ -> {
                    if (zombiesSpawnedInWave < zombiesInCurrentWave) {
                        spawnSingleZombie();
                        zombiesSpawnedInWave++;
                        spawnedZombies++;
                        updateWaveProgressBar();
                    }
                })
        );
        waveSpawner.setCycleCount(zombiesInCurrentWave);
        waveSpawner.play();

        // اگر موج آخر است، صدای موج نهایی را پخش کن
        if (currentWave == waveCount && !finalWaveSoundPlayed) {
            playFinalWaveSound();
            finalWaveSoundPlayed = true;
        }
    }

    private void moveZombie(Zombie zombie) {
        int row = (int) ((zombie.getLayoutY() - 60) / 120);
        if ((zombie instanceof SnorkelZombie || zombie instanceof DolphinRiderZombie)) {
            if (!(row == 2 || row == 3)) {
                gamePane.getChildren().remove(zombie);
                zombies.remove(zombie);
                return;
            }
        } else {
            if ((row == 2 || row == 3) && gameMode.equals("Pool")) {
                gamePane.getChildren().remove(zombie);
                zombies.remove(zombie);
                return;
            }
        }

        if (gameMode.equals("Fog")) {
            gameGrid.toBack();
            zombie.toFront();
            fogPane.toFront();
        }

        Timeline movement = new Timeline(new KeyFrame(Duration.millis(20), e -> {
            if (zombie.isAttacking() || zombie.isDead()) {
                return;
            }

            zombie.setLayoutX(zombie.getLayoutX() - zombie.getSpeed());

            // بررسی برخورد با چمن‌زن
            int rowIndex = (int) ((zombie.getLayoutY() - 60) / 120);
            if (rowIndex >= 0 && rowIndex < lawnMowers.size()) {
                LawnMower mower = lawnMowers.get(rowIndex);
                if (mower != null && !mower.isUsed() &&
                        zombie.getBoundsInParent().intersects(mower.getBoundsInParent())) {
                    mower.activate();
                    return;
                }
            }

            if (zombie.getLayoutX() < 30) {
                gameOver();
                ((Timeline) e.getSource()).stop();
                return;
            }

            checkCollisionWithPlant(zombie);
        }));
        movement.setCycleCount(Timeline.INDEFINITE);
        movement.play();
        zombie.getProperties().put("movementTimeline", movement);
    }


    private void checkCollisionWithPlant(Zombie zombie) {
        int zombieRow = (int) ((zombie.getLayoutY() - 60) / 120);
        if ((zombie instanceof SnorkelZombie || zombie instanceof DolphinRiderZombie)) {
            for (Node node : gameGrid.getChildren()) {
                if (node instanceof Pane cell && GridPane.getRowIndex(cell) == zombieRow) {
                    for (Node plantNode : cell.getChildren()) {
                        if (plantNode instanceof Pane lilyPadContainer) {
                            for (Node plant : lilyPadContainer.getChildren()) {
                                if (plant instanceof ImageView) {
                                    // کد برخورد با گیاه
                                }
                            }
                        }
                    }
                }
            }
        } else {

            for (Node node : gameGrid.getChildren()) {
                if (node instanceof Pane cell && !cell.getChildren().isEmpty()) {
                    Integer plantRow = GridPane.getRowIndex(cell);
                    if (plantRow == null) plantRow = 0;

                    if (zombieRow != plantRow) continue;

                    // بررسی همه گره‌های داخل سلول
                    for (Node plantNode : cell.getChildren()) {
                        Node plantToCheck = plantNode;

                        // اگر گیاه روی LilyPad باشد
                        if (plantNode instanceof Pane) {
                            Pane container = (Pane) plantNode;
                            if (!container.getChildren().isEmpty()) {
                                plantToCheck = container.getChildren().get(0);
                            }
                        }

                        if (plantToCheck instanceof ImageView) {
                            double zombieX = zombie.getLayoutX();
                            double plantX = cell.getLayoutX() + plantToCheck.getLayoutX();

                            if (isNear(zombieX, plantX)) {
                                if (!zombie.isAttacking()) {
                                    zombie.setAttacking(true);
                                    startEating(zombie, cell, plantToCheck);
                                }
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    private boolean isNear(double a, double b) {
        return Math.abs(a - b) < (double) 120;
    }


    private void startEating(Zombie zombie, Pane pane, Node plant) {
        int plantHealth = selectedPlant.getHealth();
        plant.setUserData(plantHealth);

        boolean isWallNut = selectedPlant.getName().equals("WallNut");
        boolean isChomper = selectedPlant.getName().equals("Chomper");
        boolean isPlantern = plant.getProperties().containsKey("isPlantern");
        ImageView plantImageView = (ImageView) plant;

        if (isChomper) {
            // متوقف کردن حرکت زامبی
            zombie.setAttacking(true);
            zombie.setSpeed(0);

            // تغییر تصویر به حالت حمله
            plantImageView.setImage(chomperAttack);
            plantImageView.setFitHeight(140);
            plantImageView.setFitWidth(150);

            // انیمیشن خوردن
            PauseTransition eatingPause = new PauseTransition(Duration.seconds(1));
            eatingPause.setOnFinished(_ -> {
                // تغییر به حالت هضم
                plantImageView.setImage(chomperEat);

                // کشتن زامبی
                zombie.takeDamage(500);
                showZombieDeath(zombie);
                zombies.remove(zombie);
                killedZombies++;

                // تاخیر قبل از بازگشت به حالت عادی
                PauseTransition digestPause = new PauseTransition(Duration.seconds(20));
                digestPause.setOnFinished(__ -> {
                    plantImageView.setImage(chomperGif);
                    plantImageView.setFitHeight(140);
                    plantImageView.setFitWidth(150);
                });
                digestPause.play();
            });
            eatingPause.play();
        } else if (isWallNut) {
            Timeline eating = new Timeline(new KeyFrame(Duration.seconds(1), _ -> {
                int currentHealth = (int) plant.getUserData();
                currentHealth -= 20;
                plant.setUserData(currentHealth);

                if (currentHealth <= 250 && currentHealth > 100) {
                    plantImageView.setImage(wallNutDamaged1);
                } else if (currentHealth <= 100 && currentHealth > 0) {
                    plantImageView.setImage(wallNutDamaged2);
                }

                if (currentHealth <= 0) {
                    pane.getChildren().remove(plant);
                    zombie.setAttacking(false);
                }
            }));
            eating.setCycleCount(Timeline.INDEFINITE);
            eating.play();
            playEatingSound();
        } else if (isPlantern) {
            Timeline eating = new Timeline(new KeyFrame(Duration.seconds(1), _ -> {
                int currentHealth = (int) plant.getUserData();
                currentHealth -= 20;
                plant.setUserData(currentHealth);

                if (currentHealth <= 0) {
                    pane.getChildren().remove(plant);
                    zombie.setAttacking(false);
                    restoreFog();
                }
            }));
            eating.setCycleCount(Timeline.INDEFINITE);
            eating.play();
            playEatingSound();
        } else {
            Timeline eating = new Timeline(new KeyFrame(Duration.seconds(1), _ -> {
                int currentHealth = (int) plant.getUserData();
                currentHealth -= 20;
                plant.setUserData(currentHealth);

                if (currentHealth <= 0) {
                    pane.getChildren().remove(plant);
                    zombie.setAttacking(false);
                }
            }));
            eating.setCycleCount(Timeline.INDEFINITE);
            eating.play();
            playEatingSound();
        }
    }

    private void restoreFog() {
        createFogOverlay();
    }

    private void playEatingSound() {
        String soundPath = Objects.requireNonNull(getClass().getResource("/org/example/plantsandzombies/music/eating.mp3")).toString();
        javafx.scene.media.Media media = new javafx.scene.media.Media(soundPath);
        javafx.scene.media.MediaPlayer player = new javafx.scene.media.MediaPlayer(media);
        activeMediaPlayers.add(player);
        player.play();
        player.setOnEndOfMedia(() -> activeMediaPlayers.remove(player));
    }


    private void startShooting(Pane cell) {
        double shootingInterval = selectedPlant.getAttackSpeed();
        Timeline shooter = new Timeline(new KeyFrame(Duration.seconds(shootingInterval), _ -> {
            Integer rowIndex = GridPane.getRowIndex(cell);
            final int rowIndexFinal = (rowIndex == null) ? 0 : rowIndex;

            boolean hasZombieInRow = zombies.stream().anyMatch(z -> {
                int zombieRow = (int) ((z.getLayoutY() - 60) / 120);
                return zombieRow == rowIndexFinal && !z.isDead();
            });

            if (!hasZombieInRow) return;

            Bullet bullet = new Bullet();
            bullet.setLayoutX(cell.getLayoutX() + gameGrid.getLayoutX() + 5);
            bullet.setLayoutY(cell.getLayoutY() + gameGrid.getLayoutY());
            gamePane.getChildren().add(bullet);

            Timeline move = new Timeline(new KeyFrame(Duration.millis(20), _ -> {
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


                        return;
                    }
                }


                if (bullet.getLayoutX() > 1400) {
                    gamePane.getChildren().remove(bullet);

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
        Timeline shooter = new Timeline(new KeyFrame(Duration.seconds(shootingInterval), _ -> {
            Integer rowIndex = GridPane.getRowIndex(cell);
            final int rowIndexFinal = (rowIndex == null) ? 0 : rowIndex;

            List<Zombie> nearbyZombies = zombies.stream()
                    .filter(z -> {
                        int zombieRow = (int) ((z.getLayoutY() - 60) / 120);
                        return zombieRow == rowIndexFinal && !z.isDead() &&
                                isZombieNear(cell, z);
                    })
                    .toList();

            if (nearbyZombies.isEmpty()) return; // اگر زامبی نزدیک نبود، شلیک نکن

            PuffShooter bullet = new PuffShooter();
            bullet.setLayoutX(cell.getLayoutX() + gameGrid.getLayoutX() + 5);
            bullet.setLayoutY(cell.getLayoutY() + gameGrid.getLayoutY() + 50);
            gamePane.getChildren().add(bullet);

            Timeline move = new Timeline(new KeyFrame(Duration.millis(20), _ -> {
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


                        return;
                    }
                }

                if (bullet.getLayoutX() > cell.getLayoutX() + gameGrid.getLayoutX() + 360) {
                    gamePane.getChildren().remove(bullet);

                }
            }));
            move.setCycleCount(Timeline.INDEFINITE);
            move.play();
        }));
        shooter.setCycleCount(Timeline.INDEFINITE);
        shooter.play();
    }

    private boolean isZombieNear(Pane cell, Zombie zombie) {
        Bounds cellBounds = cell.localToScene(cell.getBoundsInLocal());
        double cellRightEdge = cellBounds.getMaxX();

        Bounds zombieBounds = zombie.localToScene(zombie.getBoundsInLocal());
        double zombieX = zombieBounds.getMinX();

        double distance = (zombieX - cellRightEdge) / 120;

        return distance <= 3 && distance >= 0;
    }

    private void startScaredyShooting(Pane cell) {
        double shootingInterval = selectedPlant.getAttackSpeed();

        Timeline shooter = new Timeline(new KeyFrame(Duration.seconds(shootingInterval), _ -> {
            // فقط اگر گیاه در حالت عادی است شلیک کند
            for (Node node : cell.getChildren()) {
                if (node instanceof ImageView imgView && imgView.getImage().equals(scaredyShroomGif)) {
                    Integer rowIndex = GridPane.getRowIndex(cell);
                    final int rowIndexFinal = (rowIndex == null) ? 0 : rowIndex;

                    boolean hasZombieInRow = zombies.stream().anyMatch(z -> {
                        int zombieRow = (int) ((z.getLayoutY() - 60) / 120);
                        return zombieRow == rowIndexFinal && !z.isDead();
                    });

                    if (!hasZombieInRow) return;

                    PuffShooter bullet = new PuffShooter();
                    bullet.setLayoutX(cell.getLayoutX() + gameGrid.getLayoutX() + 5);
                    bullet.setLayoutY(cell.getLayoutY() + gameGrid.getLayoutY() + 30);
                    gamePane.getChildren().add(bullet);

                    Timeline move = new Timeline(new KeyFrame(Duration.millis(20), _ -> {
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


                                return;
                            }
                        }

                        if (bullet.getLayoutX() > 1400) {
                            gamePane.getChildren().remove(bullet);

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

        Timeline fearChecker = new Timeline(new KeyFrame(Duration.seconds(0.3), _ -> {
            // محاسبه موقعیت گیاه در صفحه
            Bounds plantBounds = plantImage.localToScene(plantImage.getBoundsInLocal());
            double plantRightEdge = plantBounds.getMaxX();

            // بررسی وجود زامبی در محدوده دو خانه (حدود 120 پیکسل)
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
                    plantImage.setFitHeight(110); // ارتفاع اصلی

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

        Timeline shooter = new Timeline(new KeyFrame(Duration.seconds(shootingInterval), _ -> {
            Integer rowIndex = GridPane.getRowIndex(cell);
            final int rowIndexFinal = (rowIndex == null) ? 0 : rowIndex;

            boolean hasZombieInRow = zombies.stream().anyMatch(z -> {
                int zombieRow = (int) ((z.getLayoutY() - 60) / 120);
                return zombieRow == rowIndexFinal && !z.isDead();
            });

            if (!hasZombieInRow) return;

            FumeShooter bullet = new FumeShooter();
            bullet.setLayoutX(cell.getLayoutX() + gameGrid.getLayoutX() + 5);
            bullet.setLayoutY(cell.getLayoutY() + gameGrid.getLayoutY() + 10);
            gamePane.getChildren().add(bullet);

            Timeline move = new Timeline(new KeyFrame(Duration.millis(20), _ -> {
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


                        return;
                    }
                }


                if (bullet.getLayoutX() > 1400) {
                    gamePane.getChildren().remove(bullet);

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

        Timeline shooter = new Timeline(new KeyFrame(Duration.seconds(shootingInterval), _ -> {
            Integer rowIndex = GridPane.getRowIndex(cell);
            final int rowIndexFinal = (rowIndex == null) ? 0 : rowIndex;

            boolean hasZombieInRow = zombies.stream().anyMatch(z -> {
                int zombieRow = (int) ((z.getLayoutY() - 60) / 120);
                return zombieRow == rowIndexFinal && !z.isDead();
            });

            if (!hasZombieInRow) return;

            SnowBullet bullet = new SnowBullet();
            bullet.setLayoutX(cell.getLayoutX() + gameGrid.getLayoutX() + 5);
            bullet.setLayoutY(cell.getLayoutY() + gameGrid.getLayoutY());
            gamePane.getChildren().add(bullet);

            Timeline move = new Timeline(new KeyFrame(Duration.millis(20), _ -> {
                bullet.setLayoutX(bullet.getLayoutX() + 3);

                for (Zombie z : new ArrayList<>(zombies)) {
                    if (!bullet.hasHit() && z.getBoundsInParent().intersects(bullet.getBoundsInParent())) {
                        playPengShoot();
                        bullet.markHit();

                        // آسیب به زامبی
                        z.takeDamage(selectedPlant.getAttackPower());

                        // کاهش سرعت + تغییر رنگ به آبی
                        double originalSpeed = z.getOriginalSpeed();
                        z.setSpeed(originalSpeed * 0.1);

                        // ایجاد افکت رنگ آبی
                        ColorAdjust freezeEffect = new ColorAdjust();
                        freezeEffect.setHue(-0.7);
                        freezeEffect.setSaturation(0.5);
                        z.setEffect(freezeEffect);

                        // بازگشت به حالت عادی بعد از 10 ثانیه
                        PauseTransition resetSpeed = new PauseTransition(Duration.seconds(10));
                        resetSpeed.setOnFinished(_ -> {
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


                        return;
                    }
                }

                if (bullet.getLayoutX() > 1400) {
                    gamePane.getChildren().remove(bullet);

                }
            }));
            move.setCycleCount(Timeline.INDEFINITE);
            move.play();
        }));
        shooter.setCycleCount(Timeline.INDEFINITE);
        shooter.play();
    }

    private void startStarFruitShooting(Pane cell) {
        double shootingInterval = selectedPlant.getAttackSpeed();
        Timeline shooter = new Timeline(new KeyFrame(Duration.seconds(shootingInterval), _ -> {
            Integer rowIndex = GridPane.getRowIndex(cell);
            final int rowIndexFinal = (rowIndex == null) ? 0 : rowIndex;

            boolean hasZombieInRow = zombies.stream().anyMatch(z -> {
                int zombieRow = (int) ((z.getLayoutY() - 60) / 120);
                return zombieRow == rowIndexFinal && !z.isDead();
            });

            if (!hasZombieInRow) return;

            StarFruit bullet = new StarFruit();
            bullet.setLayoutX(cell.getLayoutX() + gameGrid.getLayoutX() + 5);
            bullet.setLayoutY(cell.getLayoutY() + gameGrid.getLayoutY());
            gamePane.getChildren().add(bullet);

            Timeline move = new Timeline(new KeyFrame(Duration.millis(20), _ -> {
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


                        return;
                    }
                }


                if (bullet.getLayoutX() > 1400) {
                    gamePane.getChildren().remove(bullet);

                }
            }));
            move.setCycleCount(Timeline.INDEFINITE);
            move.play();
        }));
        shooter.setCycleCount(Timeline.INDEFINITE);
        shooter.play();
    }


    private void startShootingRepeater(Pane cell) {

        Timeline shooter = new Timeline(new KeyFrame(Duration.seconds(3), _ -> {
            Integer rowIndex = GridPane.getRowIndex(cell);
            final int rowIndexFinal = (rowIndex == null) ? 0 : rowIndex;

            boolean hasZombieInRow = zombies.stream().anyMatch(z -> {
                int zombieRow = (int) ((z.getLayoutY() - 60) / 120);
                return zombieRow == rowIndexFinal && !z.isDead();
            });

            if (!hasZombieInRow) return;

            RepeaterBullet firstBullet = new RepeaterBullet();
            firstBullet.setLayoutX(cell.getLayoutX() + gameGrid.getLayoutX() + 5);
            firstBullet.setLayoutY(cell.getLayoutY() + gameGrid.getLayoutY());
            gamePane.getChildren().add(firstBullet);

            Timeline moveFirstBullet = new Timeline(new KeyFrame(Duration.millis(20), _ -> {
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

                        return;
                    }
                }

                if (firstBullet.getLayoutX() > 1400) {
                    gamePane.getChildren().remove(firstBullet);
                }
            }));
            moveFirstBullet.setCycleCount(Timeline.INDEFINITE);
            moveFirstBullet.play();

            Timeline shootSecondBullet = new Timeline(new KeyFrame(Duration.seconds(0.5), _ -> {
                RepeaterBullet secondBullet = new RepeaterBullet();
                secondBullet.setLayoutX(cell.getLayoutX() + gameGrid.getLayoutX() + 10);
                secondBullet.setLayoutY(cell.getLayoutY() + gameGrid.getLayoutY());
                gamePane.getChildren().add(secondBullet);

                Timeline moveSecondBullet = new Timeline(new KeyFrame(Duration.millis(20), _ -> {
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
                            return;
                        }
                    }

                    if (secondBullet.getLayoutX() > 1400) {
                        gamePane.getChildren().remove(secondBullet);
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
        fadeOut.setOnFinished(_ -> {
            z.setImage(deadZombieGif);
            z.setFitWidth(270);
            z.setFitHeight(180);
            gamePane.getChildren().remove(z);
            zombies.remove(z);
            killedZombies++;

            if (killedZombies >= totalZombiesToSpawn && zombies.isEmpty()) {
                levelWon();
            }

        });

        fadeOut.play();
    }


    private boolean levelWonCalled = false;

    private void levelWon() {
        if (levelWonCalled) return;
        levelWonCalled = true;
        System.out.println("Level won - Game Mode: " + gameMode + ", Stage: " + stageNumber); // دیباگ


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
            currentUser.unlockPlant("HypnoShroom");

        }
        if (gameMode.equals("Night") && stageNumber >= 3) {
            currentUser.unlockPlant("LilyPad");
        }
        if (gameMode.equals("Pool") && stageNumber >= 3) {
            currentUser.unlockPlant("Plantern");
        }
        if (gameMode.equals("Pool") && stageNumber == 1) {
            currentUser.unlockPlant("Jalapeno");
        }
        if (gameMode.equals("Pool") && stageNumber == 2) {
            currentUser.unlockPlant("StarFruit");
        }

        if (gameMode.equals("Fog") && stageNumber == 1) {
            currentUser.unlockPlant("Chomper");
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
        pause.setOnFinished(_ -> handleBack());
        pause.play();
    }


    private boolean levelLoseCalled = false;

    private void gameOver() {
        if (levelLoseCalled) return;
        levelLoseCalled = true;
        if (zombieSpawner != null) zombieSpawner.stop();
        currentUser.incrementLosses();
        currentUser.addScore(-1400);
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
        pause.setOnFinished(_ -> handleBack());
        pause.play();
    }

    private void loadUnlockedPlants() {
        System.out.println("Unlocked plants: " + currentUser.getUnlockedPlants());
        plantBar.getChildren().clear();

        if (currentUser.getUnlockedPlants().contains("Peashooter")) {
            addPlantToBar("Peashooter", peashooterImg, 0, 3, 10, 100);
        }
        if (currentUser.getUnlockedPlants().contains("Sunflower")) {
            addPlantToBar("Sunflower", sunflowerImg, 0, 0, 0, 80);
        }
        if (currentUser.getUnlockedPlants().contains("Repeater")) {
            addPlantToBar("Repeater", repeaterImg, 0, 1, 20, 120);
        }
        if (currentUser.getUnlockedPlants().contains("WallNut")) {
            addPlantToBar("WallNut", wallNutImg, 0, 0, 0, 400);
        }
        if (currentUser.getUnlockedPlants().contains("SnowPea")) {
            addPlantToBar("SnowPea", snowPeaImg, 0, 4, 5, 90);
        }
        if (currentUser.getUnlockedPlants().contains("CherryBomb")) {
            addPlantToBar("CherryBomb", cherryBombImg, 0, 0, 100, 1);
        }
        if ("Night".equalsIgnoreCase(gameMode)) {
            if (currentUser.getUnlockedPlants().contains("PuffShroom")) {
                addPlantToBar("PuffShroom", puffShroomImg, 0, 2, 5, 90);
            }
            if (currentUser.getUnlockedPlants().contains("SunShroom")) {
                addPlantToBar("SunShroom", sunShroomImg, 0, 0, 0, 80);
            }
            if (currentUser.getUnlockedPlants().contains("FumeShroom")) {
                addPlantToBar("FumeShroom", fumeShroomImg, 0, 3, 15, 100);
            }
            if (currentUser.getUnlockedPlants().contains("IceShroom")) {
                addPlantToBar("IceShroom", iceShroomImg, 0, 0, 0, 1);
            }
            if (currentUser.getUnlockedPlants().contains("DoomShroom")) {
                addPlantToBar("DoomShroom", doomShroomImg, 0, 0, 150, 1);
            }
            if (currentUser.getUnlockedPlants().contains("ScaredyShroom")) {
                addPlantToBar("ScaredyShroom", scaredyShroomImg, 0, 2, 20, 120);
            }
            if (currentUser.getUnlockedPlants().contains("HypnoShroom")) {
                addPlantToBar("HypnoShroom", hypnoShroomImg, 0, 0, 0, 100);
            }
        }

        if (gameMode.equals("Fog")) {
            if (currentUser.getUnlockedPlants().contains("Plantern")) {
                addPlantToBar("Plantern", planternImg, 0, 0, 0, 100);
            }
        }
        if (currentUser.getUnlockedPlants().contains("Chomper")) {
            addPlantToBar("Chomper", chomperImg, 0, 0, 0, 100);
        }

        if (gameMode.equals("Pool")) {
            if (currentUser.getUnlockedPlants().contains("LilyPad")) {
                addPlantToBar("LilyPad", lilyPadImg, 0, 0, 0, 100);
            }
        }

        if (currentUser.getUnlockedPlants().contains("Jalapeno")) {
            addPlantToBar("Jalapeno", JalapenoImg, 0, 0, 0, 80);
        }
        if (currentUser.getUnlockedPlants().contains("StarFruit")) {
            addPlantToBar("StarFruit", starFruitImg, 0, 1, 0, 80);
        }

        if (currentUser.getUnlockedPlants().size() >= 4) {
            plantBar.setPrefHeight(110);
            plantBar.setSpacing(20);
        }
    }

    private void playWinUser() {
        String soundPath = getClass().getResource("/org/example/plantsandzombies/music/winner.mp3").toString();
        javafx.scene.media.Media media = new javafx.scene.media.Media(soundPath);
        javafx.scene.media.MediaPlayer player = new javafx.scene.media.MediaPlayer(media);
        activeMediaPlayers.add(player);
        player.play();
        player.setOnEndOfMedia(() -> activeMediaPlayers.remove(player));

    }

    private void playFinalWaveSound() {
        String soundPath = getClass().getResource("/org/example/plantsandzombies/music/finalWave.mp3").toString();
        javafx.scene.media.Media media = new javafx.scene.media.Media(soundPath);
        javafx.scene.media.MediaPlayer player = new javafx.scene.media.MediaPlayer(media);
        activeMediaPlayers.add(player);
        player.play();
        player.setOnEndOfMedia(() -> activeMediaPlayers.remove(player));

    }

    private void playStartZombie() {
        String soundPath = getClass().getResource("/org/example/plantsandzombies/music/comingZombie.mp3").toString();
        javafx.scene.media.Media media = new javafx.scene.media.Media(soundPath);
        javafx.scene.media.MediaPlayer player = new javafx.scene.media.MediaPlayer(media);
        activeMediaPlayers.add(player);
        player.play();
        player.setOnEndOfMedia(() -> activeMediaPlayers.remove(player));
    }

    private void updateWaveProgressBar() {
        brainIcon1.setVisible(false);
        brainIcon2.setVisible(false);
        brainIcon3.setVisible(false);

        // فقط بعد از شروع موج‌ها پیشرفت را نشان بده
        if (initialZombiesSpawned) {
            int currentWave = (int) Math.ceil((double) (spawnedZombies - 5) / ((double) (totalZombiesToSpawn - 5) / 3));

            brainIcon1.setVisible(currentWave >= 1);
            brainIcon2.setVisible(currentWave >= 2);
            brainIcon3.setVisible(currentWave >= 3);

            if (zombieIcon == null) {
                System.err.println("zombieIcon is null!");
                return;
            }

            double waveProgress = (double) zombiesSpawnedInWave / zombiesInCurrentWave;
            double totalProgress = ((currentWave - 1) + waveProgress) / waveCount;

            // محاسبه عرض جدید نوار پر شدن (از راست به چپ)
            double newWidth = totalProgress * 300;

            // محاسبه موقعیت جدید برای حفظ نقطه ثابت در سمت راست
            double newX = 300 - newWidth;

            Timeline timeline = new Timeline(
                    new KeyFrame(Duration.seconds(0.5),
                            new KeyValue(waveBarFill.prefWidthProperty(), newWidth),
                            new KeyValue(waveBarFill.layoutXProperty(), newX)
                    )
            );
            timeline.play();
        }
    }

    private boolean finalWaveSoundPlayed = false;

    private void showWaveAnnouncement(String message) {
        waveAnnouncementLabel.setText(message);
        waveAnnouncementLabel.setStyle("-fx-font-size: 36px; -fx-text-fill: red; -fx-font-weight: bold;");

        // Center the label
        waveAnnouncementLabel.setLayoutX((gamePane.getWidth() - waveAnnouncementLabel.getWidth()) / 2);
        waveAnnouncementLabel.setLayoutY(100);

        FadeTransition fadeIn = new FadeTransition(Duration.seconds(0.5), waveAnnouncementLabel);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);

        PauseTransition stay = new PauseTransition(Duration.seconds(2));

        FadeTransition fadeOut = new FadeTransition(Duration.seconds(1), waveAnnouncementLabel);
        fadeOut.setFromValue(1);
        fadeOut.setToValue(0);

        SequentialTransition sequence = new SequentialTransition(fadeIn, stay, fadeOut);
        sequence.play();
    }

    private void playGameOverSound() {
        String soundPath = getClass().getResource("/org/example/plantsandzombies/music/gameoverrr.mp3").toString();
        javafx.scene.media.Media media = new javafx.scene.media.Media(soundPath);
        javafx.scene.media.MediaPlayer player = new javafx.scene.media.MediaPlayer(media);
        activeMediaPlayers.add(player);
        player.play();
        player.setOnEndOfMedia(() -> activeMediaPlayers.remove(player));

    }

    private void playPengShoot() {
        String soundPath = getClass().getResource("/org/example/plantsandzombies/music/peng.mp3").toString();
        javafx.scene.media.Media media = new javafx.scene.media.Media(soundPath);
        javafx.scene.media.MediaPlayer player = new javafx.scene.media.MediaPlayer(media);
        activeMediaPlayers.add(player);
        player.play();
        player.setOnEndOfMedia(() -> activeMediaPlayers.remove(player));
    }

    private void playFumeShoot() {
        String soundPath = getClass().getResource("/org/example/plantsandzombies/music/fume.mp3").toString();
        javafx.scene.media.Media media = new javafx.scene.media.Media(soundPath);
        javafx.scene.media.MediaPlayer player = new javafx.scene.media.MediaPlayer(media);
        activeMediaPlayers.add(player);
        player.play();
        player.setOnEndOfMedia(() -> activeMediaPlayers.remove(player));
    }


    private void startCherryBombExplosion(Pane cell, ImageView plantImage) {
        plantImage.setVisible(false);

        // ایجاد تصویر انفجار
        ImageView explosionImage = new ImageView(new Image(getClass().getResourceAsStream(
                "/org/example/plantsandzombies/plants/cherryBomb.gif")));
        explosionImage.setFitWidth(50);
        explosionImage.setFitHeight(50);
        explosionImage.setLayoutX((cell.getPrefWidth() - 50) / 2);
        explosionImage.setLayoutY((cell.getPrefHeight() - 50) / 2);
        cell.getChildren().add(explosionImage);

        // انیمیشن بزرگ شدن
        ScaleTransition grow = new ScaleTransition(Duration.seconds(0.5), explosionImage);
        grow.setByX(1);
        grow.setByY(1);

        // انیمیشن لرزش
        Timeline shakeTimeline = new Timeline(
                new KeyFrame(Duration.millis(50), new KeyValue(explosionImage.translateXProperty(), 5)),
                new KeyFrame(Duration.millis(100), new KeyValue(explosionImage.translateXProperty(), -5)),
                new KeyFrame(Duration.millis(150), new KeyValue(explosionImage.translateXProperty(), 0))
        );
        shakeTimeline.setCycleCount(4);

        PauseTransition delay = new PauseTransition(Duration.seconds(1));
        delay.setOnFinished(_ -> {
            ImageView finalExplosion = new ImageView(new Image(getClass().getResourceAsStream(
                    "/org/example/plantsandzombies/plants/Boom.gif")));
            finalExplosion.setFitWidth(150);
            finalExplosion.setFitHeight(170);
            finalExplosion.setLayoutX(explosionImage.getLayoutX() - 50);
            finalExplosion.setLayoutY(explosionImage.getLayoutY() - 60);
            cell.getChildren().add(finalExplosion);

            cell.getChildren().remove(plantImage);
            cell.getChildren().remove(explosionImage);

            destroyZombiesInRange(cell);
            playExplosionSound();

            PauseTransition removeExplosion = new PauseTransition(Duration.seconds(1));
            removeExplosion.setOnFinished(_ -> cell.getChildren().remove(finalExplosion));
            removeExplosion.play();
        });

        grow.setOnFinished(_ -> shakeTimeline.play());
        shakeTimeline.setOnFinished(_ -> delay.play());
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
        z.setFitWidth(250);
        z.setFitHeight(200);

        PauseTransition pauseBeforeFade = new PauseTransition(Duration.seconds(2));
        pauseBeforeFade.setOnFinished(_ -> {
            FadeTransition fadeOut = new FadeTransition(Duration.seconds(1), z);
            fadeOut.setFromValue(1.0);
            fadeOut.setToValue(0.0);

            fadeOut.setOnFinished(__ -> {
                gamePane.getChildren().remove(z);
                zombies.remove(z);
                killedZombies++;
                if (killedZombies >= totalZombiesToSpawn) {
                    levelWon();
                }
            });
            fadeOut.play();
        });
        pauseBeforeFade.play();
    }

    private void playExplosionSound() {
        String soundPath = getClass().getResource("/org/example/plantsandzombies/music/bomb.mp3").toString();
        javafx.scene.media.Media media = new javafx.scene.media.Media(soundPath);
        javafx.scene.media.MediaPlayer player = new javafx.scene.media.MediaPlayer(media);
        activeMediaPlayers.add(player);
        player.play();
        player.setOnEndOfMedia(() -> activeMediaPlayers.remove(player));
    }

    private void startDoomShroomExplosion(Pane cell, ImageView plantImage) {
        Timeline shakeTimeline = new Timeline(
                new KeyFrame(Duration.millis(50), new KeyValue(plantImage.translateXProperty(), 5)),
                new KeyFrame(Duration.millis(100), new KeyValue(plantImage.translateXProperty(), -5)),
                new KeyFrame(Duration.millis(150), new KeyValue(plantImage.translateXProperty(), 0))
        );
        shakeTimeline.setCycleCount(4);

        shakeTimeline.setOnFinished(_ -> {
            ImageView explosion = new ImageView(new Image(getClass().getResourceAsStream(
                    "/org/example/plantsandzombies/plants/doomShroom.gif")));
            explosion.setFitWidth(120);
            explosion.setFitHeight(120);
            explosion.setLayoutX(plantImage.getLayoutX() - 20);
            explosion.setLayoutY(plantImage.getLayoutY() - 20);

            cell.getChildren().remove(plantImage);
            cell.getChildren().add(explosion);

            destroyZombiesInLargeRange(cell);
            playDoomShroomSound();

            PauseTransition removeExplosion = new PauseTransition(Duration.seconds(0.5));
            removeExplosion.setOnFinished(_ -> cell.getChildren().remove(explosion));
            removeExplosion.play();
            createCrater(cell);
        });
        shakeTimeline.play();
    }

    private void destroyZombiesInLargeRange(Pane cell) {
        Bounds cellBounds = cell.localToScene(cell.getBoundsInLocal());
        double centerX = cellBounds.getMinX() + cellBounds.getWidth() / 2;
        double centerY = cellBounds.getMinY() + cellBounds.getHeight() / 2;

        double explosionRadius = 400;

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

        PauseTransition pause = new PauseTransition(Duration.seconds(2));
        pause.setOnFinished(_ -> {
            FadeTransition fadeOut = new FadeTransition(Duration.seconds(1), z);
            fadeOut.setFromValue(1.0);
            fadeOut.setToValue(0.0);
            fadeOut.setOnFinished(__ -> {
                gamePane.getChildren().remove(z);
                zombies.remove(z);
                killedZombies++;
                if (killedZombies >= totalZombiesToSpawn) {
                    levelWon();
                }
            });
            fadeOut.play();
        });
        pause.play();
    }

    private void createCrater(Pane cell) {
        ImageView crater = new ImageView(new Image(getClass().getResourceAsStream(
                "/org/example/plantsandzombies/images/creater.png")));
        crater.setFitWidth(130);
        crater.setFitHeight(110);
        crater.setLayoutX(0);
        crater.setLayoutY(0);

        // غیرفعال کردن سلول برای کاشت گیاه جدید
        cell.setDisable(true);
        cell.getChildren().add(crater);

        PauseTransition reactivateCell = new PauseTransition(Duration.seconds(20));
        reactivateCell.setOnFinished(_ -> {
            FadeTransition fadeOut = new FadeTransition(Duration.seconds(2), crater);
            fadeOut.setFromValue(1.0);
            fadeOut.setToValue(0.0);
            fadeOut.setOnFinished(_ -> {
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
        activeMediaPlayers.add(player);
        player.play();
        player.setOnEndOfMedia(() -> activeMediaPlayers.remove(player));

    }

    private void updateStageAndWaveLabels() {
        stageLabel.setText("Stage: " + stageNumber);
        wavesRemainingLabel.setText("Waves Remaining: " + (waveCount - currentWave));
    }

    public void killZombiesInRow(int row) {
        List<Zombie> zombiesToRemove = new ArrayList<>();

        for (Zombie zombie : zombies) {
            int zombieRow = (int) ((zombie.getLayoutY() - 60) / 120);
            if (zombieRow == row) {
                zombiesToRemove.add(zombie);
                showZombieDeath(zombie);
            }
        }

        zombies.removeAll(zombiesToRemove);
        killedZombies += zombiesToRemove.size();

        if (killedZombies >= totalZombiesToSpawn && zombies.isEmpty()) {
            levelWon();
        }
    }

    public void removeLawnMower(LawnMower mower) {
        lawnMowers.remove(mower);
        gamePane.getChildren().remove(mower);
    }

    private void startChomperEating(Pane cell) {
        final Zombie[] closestZombieHolder = new Zombie[1];

        Timeline checkForZombies = new Timeline(new KeyFrame(Duration.seconds(0.5), event -> {
            Integer row = GridPane.getRowIndex(cell);
            if (row == null) row = 0;

            // پیدا کردن نزدیک‌ترین زامبی در ردیف
            closestZombieHolder[0] = null;
            double minDistance = Double.MAX_VALUE;

            for (Zombie zombie : zombies) {
                int zombieRow = (int) ((zombie.getLayoutY() - 60) / 120);
                if (zombieRow == row && !zombie.isDead() && !zombie.isAttacking()) {
                    double distance = zombie.getLayoutX();
                    if (distance < minDistance && distance < 200) {
                        minDistance = distance;
                        closestZombieHolder[0] = zombie;
                    }
                }
            }

            if (closestZombieHolder[0] != null) {
                Timeline timeline = (Timeline) event.getSource();
                timeline.stop();

                ImageView plant = (ImageView) cell.getChildren().getFirst();
                plant.setImage(chomperAttack);

                closestZombieHolder[0].setAttacking(true);
                closestZombieHolder[0].setSpeed(0);

                PauseTransition eatingPause = new PauseTransition(Duration.seconds(4));
                eatingPause.setOnFinished(e -> {
                    plant.setImage(chomperEat);

                    closestZombieHolder[0].takeDamage(500);
                    showZombieDeath(closestZombieHolder[0]);
                    zombies.remove(closestZombieHolder[0]);
                    killedZombies++;

                    PauseTransition digestPause = new PauseTransition(Duration.seconds(20));
                    digestPause.setOnFinished(e2 -> {
                        plant.setImage(chomperGif);

                        startChomperEating(cell);
                    });
                    digestPause.play();
                });
                eatingPause.play();
            }
        }));
        checkForZombies.setCycleCount(Timeline.INDEFINITE);
        checkForZombies.play();
    }


    private void clearFogAroundCell(Pane cell) {
        if (!gameMode.equals("Fog")) return;

        Bounds cellBounds = cell.localToScene(cell.getBoundsInLocal());
        double centerX = cellBounds.getMinX() + cellBounds.getWidth() / 2;
        double centerY = cellBounds.getMinY() + cellBounds.getHeight() / 2;
        double radius = 200;

        List<Node> fogNodesToRemove = new ArrayList<>();

        for (Node node : fogPane.getChildren()) {
            if (node instanceof ImageView) {
                Bounds nodeBounds = node.localToScene(node.getBoundsInLocal());
                double nodeX = nodeBounds.getMinX() + nodeBounds.getWidth() / 2;
                double nodeY = nodeBounds.getMinY() + nodeBounds.getHeight() / 2;

                double distance = Math.sqrt(Math.pow(nodeX - centerX, 2) + Math.pow(nodeY - centerY, 2));

                if (distance <= radius) {
                    fogNodesToRemove.add(node);
                }
            }
        }

        fogPane.getChildren().removeAll(fogNodesToRemove);


        for (Node node : cell.getChildren()) {
            if (node instanceof ImageView) {
                node.getProperties().put("isPlantern", true);
            }
        }
    }

    private void startHypnotizing(Pane cell, ImageView plantImage) {
        Timeline hypnoChecker = new Timeline(new KeyFrame(Duration.seconds(0.3), event -> {
            Integer row = GridPane.getRowIndex(cell);
            if (row == null) row = 0;

            for (Zombie zombie : new ArrayList<>(zombies)) {
                int zombieRow = (int) ((zombie.getLayoutY() - 60) / 120);

                if (zombieRow == row && !zombie.isDead() && !zombie.isHypnotized() &&
                        zombie.getBoundsInParent().intersects(cell.getBoundsInParent())) {

                    hypnotizeZombie(zombie);

                    cell.getChildren().remove(plantImage);
                    return;
                }
            }
        }));
        hypnoChecker.setCycleCount(Timeline.INDEFINITE);
        hypnoChecker.play();

        plantImage.getProperties().put("hypnoChecker", hypnoChecker);
    }

    private void hypnotizeZombie(Zombie zombie) {
        zombie.setHypnotized(true);

        ColorAdjust purpleEffect = new ColorAdjust();
        purpleEffect.setHue(0.7564);
        zombie.setEffect(purpleEffect);
        zombie.setScaleX(-1);

        double originalSpeed = zombie.getSpeed();
        double hypnoSpeed = originalSpeed * 1.5;
        zombie.setSpeed(hypnoSpeed);
        Timeline originalMovement = (Timeline) zombie.getProperties().get("movementTimeline");
        if (originalMovement != null) {
            originalMovement.stop();
        }

        // ایجاد حرکت معکوس
        Timeline reversedMovement = new Timeline(new KeyFrame(Duration.millis(20), e -> {
            zombie.setLayoutX(zombie.getLayoutX() + zombie.getSpeed()); // حرکت به راست

            if (zombie.getLayoutX() > 1400) {
                gamePane.getChildren().remove(zombie);
                zombies.remove(zombie);
            }

            checkHypnoZombieCollisions(zombie);
        }));
        reversedMovement.setCycleCount(Timeline.INDEFINITE);
        reversedMovement.play();

        zombie.getProperties().put("movementTimeline", reversedMovement);
    }

    private void checkHypnoZombieCollisions(Zombie hypnoZombie) {
        for (Zombie zombie : new ArrayList<>(zombies)) {
            if (!zombie.isHypnotized() && !zombie.isDead() &&
                    zombie.getBoundsInParent().intersects(hypnoZombie.getBoundsInParent())) {

                zombie.takeDamage(10);

                if (zombie.isDead()) {
                    showZombieDeath(zombie);
                    zombies.remove(zombie);
                }
            }
        }
    }

    private void startJalapenoExplosion(Pane cell, ImageView plantImage) {
        // 1. انیمیشن آماده شدن گیاه
        ScaleTransition prepare = new ScaleTransition(Duration.seconds(1), plantImage);
        prepare.setByX(0.2);
        prepare.setByY(0.2);

        prepare.setOnFinished(_ -> {
            // 2. تغییر تصویر به حالت آتش
            plantImage.setImage(JalapenoFireGif);

            // 3. پیدا کردن ردیف مربوطه
            Integer rowIndex = GridPane.getRowIndex(cell);
            if (rowIndex == null) rowIndex = 0;

            // 4. محاسبه موقعیت و ابعاد ردیف
            double startX = 0;
            double endX = gameGrid.getWidth();
            double centerY = 60 + rowIndex * 120;

            // 5. ایجاد یک تصویر آتش بزرگ برای کل ردیف
            ImageView fireWall = new ImageView(JalapenoFireGif);
            fireWall.setFitHeight(120);
            fireWall.setFitWidth(endX - startX);
            fireWall.setLayoutX(startX);
            fireWall.setLayoutY(centerY - 60);

            // 6. اضافه کردن به صحنه
            gamePane.getChildren().add(fireWall);
            fireWall.toFront();

            // 7. افکت چشمک زدن آتش
            FadeTransition flicker = new FadeTransition(Duration.seconds(0.2), fireWall);
            flicker.setFromValue(0.8);
            flicker.setToValue(1.0);
            flicker.setCycleCount(Animation.INDEFINITE);
            flicker.setAutoReverse(true);
            flicker.play();

            // 8. پخش صدای انفجار
            playJalapenoSound();

            // 9. نابودی فوری تمام زامبی‌های ردیف
            killAllZombiesInRow(rowIndex);

            // 10. مکث 4 ثانیه و سپس حذف
            PauseTransition duration = new PauseTransition(Duration.seconds(4));
            duration.setOnFinished(__ -> {
                gamePane.getChildren().remove(fireWall);
                cell.getChildren().remove(plantImage);
            });
            duration.play();
        });

        prepare.play();
    }

    private void killAllZombiesInRow(int row) {
        List<Zombie> zombiesToRemove = new ArrayList<>();

        for (Zombie zombie : zombies) {
            int zombieRow = (int) ((zombie.getLayoutY() - 60) / 120);
            if (zombieRow == row) {
                zombiesToRemove.add(zombie);
                showJalapenoDeath(zombie);
            }
        }

        zombies.removeAll(zombiesToRemove);
        killedZombies += zombiesToRemove.size();

        if (killedZombies >= totalZombiesToSpawn && zombies.isEmpty()) {
            levelWon();
        }
    }

    private void showJalapenoDeath(Zombie z) {
        // تغییر تصویر زامبی به حالت سوخته
        Image charredZombie = new Image(getClass().getResourceAsStream(
                "/org/example/plantsandzombies/zombies/deadZombie.gif"));
        z.setImage(charredZombie);
        z.setFitWidth(250);
        z.setFitHeight(200);

        // مکث 2 ثانیه قبل از شروع fade out
        PauseTransition pause = new PauseTransition(Duration.seconds(2));
        pause.setOnFinished(_ -> {
            // انیمیشن محو شدن
            FadeTransition fadeOut = new FadeTransition(Duration.seconds(2), z);
            fadeOut.setFromValue(1.0);
            fadeOut.setToValue(0.0);
            fadeOut.setOnFinished(__ -> {
                gamePane.getChildren().remove(z);
                zombies.remove(z);
                killedZombies++; // افزایش شمارنده زامبی‌های کشته شده

                // بررسی پایان سطح
                if (killedZombies >= totalZombiesToSpawn && zombies.isEmpty()) {
                    levelWon();
                }
            });
            fadeOut.play();
        });
        pause.play();
    }

    private void playJalapenoSound() {
        String soundPath = getClass().getResource("/org/example/plantsandzombies/music/jalapeno.mp3").toString();
        Media media = new Media(soundPath);
        MediaPlayer player = new MediaPlayer(media);
        activeMediaPlayers.add(player);
        player.play();
        player.setOnEndOfMedia(() -> activeMediaPlayers.remove(player));
    }
}

