package org.example.plantsandzombies.Model;

import javafx.scene.image.Image;

public class Plant {
    private final String name;
    private final Image icon;
    private final int cost;
    private final double attackSpeed;
    private final int attackPower;
    private final int health;
    private final int cooldownSeconds;


    public Plant(String name, Image icon, int cost, double attackSpeed,int attackPower, int health,int cooldownSeconds) {
        this.name = name;
        this.icon = icon;
        this.cost = cost;
        this.attackSpeed = attackSpeed;
        this.attackPower=attackPower;
        this.health = health;
        this.cooldownSeconds = cooldownSeconds;

    }

    public String getName() { return name; }
    public Image getIcon() { return icon; }
    public int getCost() { return cost; }
    public double getAttackSpeed() { return attackSpeed; }
    public int getAttackPower() {
        return attackPower;
    }
    public int getHealth() { return health; }
    public int getCooldownSeconds() {
        return cooldownSeconds;
    }
}