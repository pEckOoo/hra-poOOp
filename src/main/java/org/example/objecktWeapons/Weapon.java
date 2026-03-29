package org.example.objecktWeapons;

public abstract class Weapon {
    private int weaponPower;
    private int weaponDurability;
    private int criticalChance;

    public Weapon(int weaponPower, int weapondurability, int criticalChance) {
        this.weaponPower = weaponPower;
        this.weaponDurability = weaponDurability;
        this.criticalChance = criticalChance;
    }
    public int getWeaponPower() {
        return weaponPower;
    }
    public int getDurability() {
        return weaponDurability;
    }
    public int getCriticalChance() {
        return criticalChance;
    }
}
