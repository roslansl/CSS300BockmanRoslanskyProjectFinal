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
 * File Name: Warrior.java
 * Description: Add a complete description of the file. This should be a
 * paragraph that gives a full description of the problem.

 * Method Name: methodName
 * Description: Add a complete description of the function.
 *
 * @param describe the parameters for the method.
 * @return describe what is returned from the method
 * (delete this if it is a void method)
 */
public class Warrior extends BattleCharacter implements Attackable {

    private int defense;

    public Warrior(String name, int health, int attackPower, int defense) {
        super(name, health, attackPower);
        this.defense = defense;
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
        enemy.setHealth(enemy.getHealth() - damage);
        System.out.println(getName() + " attacks " + enemy.getName() + " for " + damage + " damage!");
    }

    @Override
    public String returnType() {
        return "Warrior";
    }


    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    //Change this later******
    @Override
    public String toString() {
        return "Warrior{" +
                "name='" + getName() + '\'' +
                ", health=" + getHealth() +
                ", attackPower=" + getAttackPower() +
                ", defense=" + getDefense() +
                '}';
    }
}
