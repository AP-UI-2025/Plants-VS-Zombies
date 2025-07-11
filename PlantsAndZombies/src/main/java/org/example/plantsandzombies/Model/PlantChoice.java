package org.example.plantsandzombies.Model;

import javafx.scene.image.Image;

public class PlantChoice {
    private String name;
    private Image icon;
    private int cost;

    public PlantChoice(String name, Image icon, int cost) {
        this.name = name;
        this.icon = icon;
        this.cost = cost;
    }

    public String getName() { return name; }
    public Image getIcon() { return icon; }
    public int getCost() { return cost; }
}
