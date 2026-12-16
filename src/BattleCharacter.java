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

 * Method Name: methodName
 * Description: Add a complete description of the function.
 *
 * @param describe the parameters for the method.
 * @return describe what is returned from the method
 * (delete this if it is a void method)
 */


public abstract class BattleCharacter {
    private int health;
    private int attack;
    public String name;

    public BattleCharacter(int health, int power, String name){
        this.health = health;
        this.attack = attack;
        this.name = name;
    }

    public int getHealth(){
        return health;
    }
    public int getPower(){
        return attack;
    }
    public String getName(){
        return name;
    }
}
