package org.example.utils;

public class UtilsDamage {
    public static int calculateDamage(int weaponPower, int weaponDurability, int crticalChance) {
        int damage = weaponPower - weaponDurability + crticalChance;
        return Math.max(damage, 0);
    }
}
