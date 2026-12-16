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
 * File Name: BattleManager.java
 * Description: Add a complete description of the file. This should be a
 * paragraph that gives a full description of the problem.

 * Method Name: methodName
 * Description: Add a complete description of the function.
 *
 * @param describe the parameters for the method.
 * @return describe what is returned from the method
 * (delete this if it is a void method)
 */

import java.util.Random;

public class BattleManager {


    private BattleCharacter character;
    private BattleCharacter enemy;

    public BattleManager() {
        generateEnemy();
    }


    public void generateEnemy() {
        Random rand = new Random();
        int enemyType = rand.nextInt(2);
        int enemyHealth = rand.nextInt(51) + 50; // Random health between 50 and 100
        int enemyAttackPower = rand.nextInt(11) + 5; // Random attack power between 5 and 15
        int enemyDefense = rand.nextInt(6) + 5; // Random defense between 5 and 10
        int enemyMagicPower = rand.nextInt(6) + 5; // Random magic power between 5 and 10
        if (enemyType == 0) {
            this.enemy = new Warrior("Enemy Warrior", enemyHealth, enemyAttackPower, enemyDefense);
        } else {
            this.enemy = new Mage("Enemy Mage", enemyHealth, enemyAttackPower, enemyMagicPower);
        }
    }


    public void battle() {
        System.out.println("A wild " + enemy.returnType() + " appears!");
        while (character.getHealth() > 0 && enemy.getHealth() > 0) {
            character.attack(enemy);
            if (enemy.getHealth() <= 0) {
                System.out.println(enemy.getName() + " has been defeated!");
                break;
            }
            enemy.attack(character);
            if (character.getHealth() <= 0) {
                System.out.println(character.getName() + " has been defeated!");
                break;
            }
        }
        generateEnemy(); // Generate a new enemy for the next battle
    }










    public BattleCharacter getCharacter() {
        return character;
    }
    public void setCharacter(BattleCharacter character) {
        this.character = character;
    }
    public BattleCharacter getEnemy() {
        return enemy;
    }
    public void setEnemy(BattleCharacter enemy) {
        this.enemy = enemy;
    }


}
