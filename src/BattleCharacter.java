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
 * File Name: BattleCharacter.java
 * Description: Add a complete description of the file. This should be a
 * paragraph that gives a full description of the problem.
 */
public abstract class BattleCharacter implements Attackable {
    
    private String name;
    private int health;
    private int attackPower;


    /**
     * Method Name: BattleCharacter()
     * Description: Creates a character with the supplied name, health, and attack power.
     *
     * @param name the character's name
     * @param health the character's starting health
     * @param attackPower the character's attack power
     */
    public BattleCharacter(String name, int health, int attackPower) {
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
    }

    /**
     * Method Name: toString()
     * Description: Returns a string representation of this character.
     *
     * @return the character's string representation
     */
    public abstract String toString();

    /**
     * Method Name: returnType()
     * Description: Gets the concrete type of this character.
     *
     * @return the character type
     */
    public abstract String returnType();

    /**
     * Method Name: getName()
     * Description: Gets this character's name.
     *
     * @return the character's name
     */
    public String getName() {
        return name;
    }

    /**
     * Method Name: getHealth()
     * Description: Gets this character's current health.
     *
     * @return the character's current health
     */
    public int getHealth() {
        return health;
    }

    /**
     * Method Name: setHealth()
     * Description: Updates this character's health.
     *
     * @param health the new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Method Name: getAttackPower()
     * Description: Gets this character's attack power.
     *
     * @return the character's attack power
     */
    public int getAttackPower() {
        return attackPower;
    }

    /**
     * Method Name: setAttackPower()
     * Description: Updates this character's attack power.
     *
     * @param attackPower the new attack power
     */
    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }

    /**
     * Method Name: setName()
     * Description: Updates this character's name.
     *
     * @param name the new character name
     */
    public void setName(String name) {
        this.name = name;
    }

}
