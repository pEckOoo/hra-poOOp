package org.example.objectsWarriors;

import org.example.obejcktArmors.Armor;
import org.example.objecktWeapons.Weapon;
import org.example.utils.UtilsDamage;

public abstract class Warrior {
    // max health, attack power, defense power, speed
    private int attackPower;
    private int defensePower;
    private int maxHealth;
    private int speed;
    protected Weapon weapon;
    protected Armor armor;

    private boolean isAttackable;
    private boolean isDefendable;

//    private int attackCount;
//    private int defendCount;

    // constructor
        public Warrior(int maxHealth, int attackPower, int defensePower, int speed) {
            this.maxHealth = maxHealth;
            this.attackPower = attackPower;
            this.defensePower = defensePower;
            this.speed = speed;


            isAttackable = true;
            isDefendable = true;

//            attackCount = 0;
//            defendCount = 0;
        }

        // getters and setters
    protected void attack (Warrior warrior) {
        isAttackable = true;
        if (warrior.isAttackable) {
            int damage = UtilsDamage.calculateDamage(weapon.getWeaponPower(), weapon.getDurability(), weapon.getCriticalChance());
            if (damage > 0) {
                warrior.maxHealth -= damage;
            }
        }
    }

    protected void defend (Warrior warrior) {
        isDefendable = true;
        if (warrior.isDefendable) {
            int defense = armor.getArmorPower() + defensePower;
            if (defense > 0) {
                maxHealth += defense;
            }
        }
    }

    public int getMaxHealth() {
        return maxHealth;
    }
    public int getAttackPower() {
        return attackPower;
    }
    public int getDefensePower() {
        return defensePower;
    }
    public int getSpeed() {
        return speed;
    }
}
