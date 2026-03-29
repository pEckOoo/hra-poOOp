package org.example.objectsWarriors;

import org.example.objecktWeapons.Sword;
import org.example.obejcktArmors.ClasickArmor;


public class Defender extends Warrior{
    public Defender(int maxHealth, int attackPower, int defensePower, int speed) {
        super(maxHealth, attackPower, defensePower, speed);
        this.weapon = new Sword(40, 120, 10);
        this.armor = new ClasickArmor(50, 150, 60);

       Warrior warrior = new Defender(125, 40, 70, 25);
    }
}
