package org.example.plantsandzombies.Model;

import javafx.scene.image.Image;

public class PlantChoice {
    private final String name;
    private final Image icon;
    private final int cost;
    private final double attackSpeed;
    private final int attackPower;
    private final int health;


    public PlantChoice(String name, Image icon, int cost, double attackSpeed,int attackPower, int health) {
        this.name = name;
        this.icon = icon;
        this.cost = cost;
        this.attackSpeed = attackSpeed;
        this.attackPower=attackPower;
        this.health = health;
    }

    public String getName() { return name; }
    public Image getIcon() { return icon; }
    public int getCost() { return cost; }
    public double getAttackSpeed() { return attackSpeed; }
    public int getAttackPower() {
        return attackPower;
    }
    public int getHealth() { return health; }
}