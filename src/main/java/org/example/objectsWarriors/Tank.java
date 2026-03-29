package org.example.objectsWarriors;

import org.example.obejcktArmors.Armor;
import org.example.obejcktArmors.ClasickArmor;
import org.example.objecktWeapons.Sword;


public class Tank extends Warrior {
    public Tank(int maxHealth, int attackPower, int defensePower, int speed) {
        super(maxHealth, attackPower, defensePower, speed);
        this.weapon = new Sword(80, 70, 70);
        this.armor = new ClasickArmor(100, 100, 55);

        Warrior warrior = new Tank(110, 80, 30, 80);
    }
}
