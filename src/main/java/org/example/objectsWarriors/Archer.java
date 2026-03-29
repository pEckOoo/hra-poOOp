package org.example.objectsWarriors;

import org.example.obejcktArmors.LightArmor;
import org.example.objecktWeapons.Bow;

public class Archer extends Warrior {

    public Archer(int maxHealth, int attackPower, int defensePower, int speed) {
        super(maxHealth, attackPower, defensePower, speed);
        this.weapon = new Bow(60, 80, 80);
        this.armor = new LightArmor(30, 80, 20);
        new Archer(110, 50, 20, 110);
    }
}
