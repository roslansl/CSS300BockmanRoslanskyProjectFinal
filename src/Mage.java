/*
 * I certify that the Java code I am submitting is all my own work.
 * None of the code is copied from any source or any person.
 * I did not use AI to generate the code for my program.
 * Signed: Logan Bockman and Lauren Roslansky
 * Date: 12/10/2026
 */
/**
 * @author Logan Bockman and Lauren Roslansky
 * Date: 12/10/2026
 * Class: CSS300
 * Assignment: Project - Final
 * File Name: Mage.java
 * Description: Add a complete description of the file. This should be a
 * paragraph that gives a full description of the problem.

 * Method Name: methodName
 * Description: Add a complete description of the function.
 *
 * @param
 * @return describe what is returned from the method
 * (delete this if it is a void method)
 */

public class Mage extends BattleCharacter implements Attackable {

    private int MagicPower;

    public Mage(String name, int health, int attackPower, int MagicPower) {
        super(name, health, attackPower);
        this.MagicPower = MagicPower;
    }

    @Override
    public void attack(BattleCharacter enemy) {
        int damage = getAttackPower();
        if (enemy.returnType().equals("Warrior")) {
            Warrior warriorEnemy = (Warrior) enemy;
            damage -= warriorEnemy.getDefense();
            if (damage < 0) {
                damage = 0;
            }
        }
        damage += MagicPower;
        enemy.setHealth(enemy.getHealth() - damage);
        System.out.println(getName() + " attacks " + enemy.getName() + " for " + damage + " damage!");
    }

    @Override
    public String returnType() {
        return "Mage";
    }


    public int getMagicPower() {
        return MagicPower;
    }

    public void setMagicPower(int MagicPower) {
        this.MagicPower = MagicPower;
    }

    //Change this later******
    @Override
    public String toString() {
        return "Mage{" +
                "name='" + getName() + '\'' +
                ", health=" + getHealth() +
                ", attackPower=" + getAttackPower() +
                ", MagicPower=" + getMagicPower() +
                '}';
    }
}

}
public String toString(){
    retun (getType() + "|" + getHealth())
}