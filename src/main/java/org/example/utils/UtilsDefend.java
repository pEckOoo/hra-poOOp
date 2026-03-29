package org.example.utils;

public class UtilsDefend {
    public static int calculateDefense(int armorPower, int durability, int weight) {
        int defense = armorPower + durability - weight;
        return Math.max(defense, 0);
    }
}
