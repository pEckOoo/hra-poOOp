package org.example.obejcktArmors;

public abstract class Armor  {
    private int armorPower;
    private int durability;
    private int weight;

    public Armor(int armorPower, int durability, int weight) {
        this.armorPower = armorPower;
        this.durability = durability;
        this.weight = weight;
    }
    public int getArmorPower() {
        return armorPower;
    }
    public int getDurability() {
        return durability;
    }
    public int getWeight() {
        return weight;
    }
}
