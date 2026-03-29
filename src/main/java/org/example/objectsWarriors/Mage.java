package org.example.objectsWarriors;

import org.example.obejcktArmors.Armor;
import org.example.obejcktArmors.LightArmor;
import org.example.objecktWeapons.Weapon;
import org.example.objecktWeapons.WizardStaff;

public class Mage extends Warrior{
    public Mage(int maxHealth, int attackPower, int defensePower, int speed) {
        super(maxHealth, attackPower, defensePower, speed);
        this.weapon = new WizardStaff(120, 90, 90);
        this.armor = new LightArmor(50, 40, 10);

        Warrior warrior = new Mage(100, 80, 30, 90);
    }
}
