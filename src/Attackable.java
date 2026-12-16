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
public interface Attackable {

    /**
     * Method Name: attack()
     * Description: Attacks the specified character.
     *
     * @param enemy the character being attacked
     */
    void attack(BattleCharacter enemy);
}
