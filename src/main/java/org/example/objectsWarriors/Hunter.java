package org.example.objectsWarriors;

import org.example.obejcktArmors.LightArmor;
import org.example.objecktWeapons.LightSword;

public class Hunter extends Warrior{
    public Hunter(int maxHealth, int attackPower, int defensePower, int speed) {
        super(maxHealth, attackPower, defensePower, speed);
        this.weapon = new LightSword(105, 100, 100);
        this.armor = new LightArmor(30, 60, 20);

        Warrior warrior = new Hunter(105, 70, 10, 110);
    }
}
