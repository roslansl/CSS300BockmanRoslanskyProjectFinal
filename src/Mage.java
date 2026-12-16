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
    private int mana;

    public Mage(String type, String name, int health, int attack,  int power){
        super(health,attack, name);
        this.mana = mana;
    }
    public int getMana(){
        return mana;
    }
}
public String toString(){
    retun (getType() + "|" + getHealth())
}