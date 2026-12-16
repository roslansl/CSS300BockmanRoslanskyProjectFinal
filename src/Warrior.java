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
public class Warrior extends BattleCharacter implements Attackable {

    private int defense;

    /**
     * Method Name: Warrior()
     * Description: Creates a warrior with the supplied name, health, 
     * attack power, and defense.
     *
     * @param name the warrior's name
     * @param health the warrior's starting health
     * @param attackPower the warrior's attack power
     * @param defense the warrior's defense
     */
    public Warrior(String name, int health, int attackPower, int defense) {
        super(name, health, attackPower);
        this.defense = defense;
    }

    /**
     * Method Name: attack()
     * Description: Attacks an enemy, reducing damage by the enemy's 
     * defense when applicable.
     *
     * @param enemy the character being attacked
     */
    @Override
    public void attack(BattleCharacter enemy) {

        int damage = getAttackPower();

        //If the enemy is a warrior, reduce damage by their defense
        if (enemy.returnType().equals("Warrior")) {
            Warrior warriorEnemy = (Warrior) enemy;
            damage -= warriorEnemy.getDefense();

            //Ensure that damage does not go below zero
            if (damage < 0) {
                damage = 0;
            }
        }

        //Apply damage to the enemy's health
        enemy.setHealth(enemy.getHealth() - damage);
        System.out.println(getName() + " attacks " + enemy.getName() + " for " + damage + " damage!");
    }


    /**
     * Method Name: returnType()
     * Description: Gets this character's type.
     *
     * @return the character type, "Warrior"
     */
    @Override
    public String returnType() {
        return "Warrior";
    }


    /**
     * Method Name: getDefense()
     * Description: Gets this warrior's defense.
     *
     * @return the warrior's defense
     */
    public int getDefense() {
        return defense;
    }


    /**
     * Method Name: setDefense()
     * Description: Updates this warrior's defense.
     *
     * @param defense the new defense value
     */
    public void setDefense(int defense) {
        this.defense = defense;
    }


    /**
     * Method Name: toString()
     * Description: Creates a pipe-delimited representation of this warrior.
     *
     * @return the warrior's type, name, health, attack power, and defense
     */
    @Override
    public String toString() {

        //Formatted for file output
        return this.returnType() + "|" + this.getName() + "|" + 
        this.getHealth() + "|" + this.getAttackPower() + "|" 
        + this.getDefense();
    }
}
