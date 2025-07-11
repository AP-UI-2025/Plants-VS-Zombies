package org.example.plantsandzombies.View;

import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class GameBoard {

    private final int rows = 5;
    private final int cols = 9;
    private final int cellSize = 80;
    private final Color green = Color.web("#A2D149");
    private final Color lightGreen = Color.web("#AAD751");

    public GridPane createBoard() {
        GridPane grid = new GridPane();
        grid.setHgap(0);
        grid.setVgap(0);

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                Pane cell = new Pane();
                cell.setPrefSize(cellSize, cellSize);

                if ((row + col) % 2 == 0)
                    cell.setStyle("-fx-background-color: #" + green.toString().substring(2));
                else
                    cell.setStyle("-fx-background-color: #" + lightGreen.toString().substring(2));

                grid.add(cell, col, row);
            }
        }

        return grid;
    }
}
