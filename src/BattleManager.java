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
 * Description: This assignment asked us to create a program that allows the 
 * user to play a game of monster battle arena. The user has the option to 
 * view all of the characters, add a new character, and battle an opponent. 
 * In addition to playing the game, the user can save the team they 
 * have created, 
 * as well as load their team. If the user chooses to create a new character 
 * they must select between a warrior or a mage. Once selected they can name 
 * their character, determine how much health and attack power they will have 
 * and depending on their character choice they can choose the amount of 
 * defense/ attack power their character will have. When the user is finished 
 * they can pick the menu choice of 6, the program will print out a goodbye 
 * message and then close.
 */
import java.util.Random;

public class BattleManager {


    private BattleCharacter character;
    private BattleCharacter enemy;

    /**
     * Method Name: BattleManager()
     * Description: Creates a battle manager and generates its first enemy.
     */
    public BattleManager() {
        generateEnemy();
    }


    /**
     * Method Name: generateEnemy()
     * Description: Generates a random warrior or mage enemy with 
     * randomized combat statistics.
     */
    public void generateEnemy() {

        // Randomly generate enemy type and stats
        Random rand = new Random();
        int enemyType = rand.nextInt(2);
        int enemyHealth = rand.nextInt(51) + 50; 
        int enemyAttackPower = rand.nextInt(11) + 5; 
        int enemyDefense = rand.nextInt(6) + 5; 
        int enemyMagicPower = rand.nextInt(6) + 5; 
        if (enemyType == 0) {
            this.enemy = new Warrior("Enemy Warrior", enemyHealth, 
            enemyAttackPower, enemyDefense);
        } else {
            this.enemy = new Mage("Enemy Mage", enemyHealth, 
            enemyAttackPower, enemyMagicPower);
        }
    }


    /**
     * Method Name: battle()
     * Description: Runs a turn-based battle between the 
     * selected character and the current enemy.
     */
    public void battle() {

        System.out.println("A wild " + enemy.returnType() + " appears!");

        // Battle loop continues until one character's health drops 
        // to zero or below
        while (character.getHealth() > 0 && enemy.getHealth() > 0) {
            character.attack(enemy);
            if (enemy.getHealth() <= 0) {
                System.out.println(enemy.getName() + " has been defeated!");
                break;
            }
            enemy.attack(character);
            if (character.getHealth() <= 0) {
                System.out.println(character.getName() + 
                " has been defeated!");
                break;
            }
        }
        generateEnemy(); // Generate a new enemy for the next battle
    }










    /**
     * Method Name: getCharacter()
     * Description: Gets the character selected for battle.
     *
     * @return the selected character, or {@code null} 
     * if none has been selected
     */
    public BattleCharacter getCharacter() {
        return character;
    }

    /**
     * Method Name: setCharacter()
     * Description: Sets the character to use in battle.
     *
     * @param character the character selected for battle
     */
    public void setCharacter(BattleCharacter character) {
        this.character = character;
    }

    /**
     * Method Name: getEnemy()
     * Description: Gets the current enemy.
     *
     * @return the current enemy
     */
    public BattleCharacter getEnemy() {
        return enemy;
    }

    /**
     * Method Name: setEnemy()
     * Description: Replaces the current enemy.
     *
     * @param enemy the new enemy
     */
    public void setEnemy(BattleCharacter enemy) {
        this.enemy = enemy;
    }


}
