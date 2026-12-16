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
public class Mage extends BattleCharacter implements Attackable {

    private int MagicPower;

    /**
     * Method Name: Mage()
     * Description: Creates a mage with the supplied name, health, attack 
     * power, and magic power.
     *
     * @param name the mage's name
     * @param health the mage's starting health
     * @param attackPower the mage's base attack power
     * @param MagicPower the mage's magic power
     */
    public Mage(String name, int health, int attackPower, int MagicPower) {
        super(name, health, attackPower);
        this.MagicPower = MagicPower;
    }

    /**
     * Method Name: attack()
     * Description: Attacks an enemy, applying the mage's magic power 
     * and any warrior defense.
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
            if (damage < 0) {
                damage = 0;
            }
        }

        //Apply magic power to the damage
        damage += MagicPower;
        enemy.setHealth(enemy.getHealth() - damage);
        System.out.println(getName() + " attacks " + enemy.getName() 
        + " for " + damage + " damage!");
    }

    /**
     * Method Name: returnType()
     * Description: Gets this character's type.
     *
     * @return the character type, "Mage"
     */
    @Override
    public String returnType() {
        return "Mage";
    }


    /**
     * Method Name: getMagicPower()
     * Description: Gets this mage's magic power.
     *
     * @return the mage's magic power
     */
    public int getMagicPower() {
        return MagicPower;
    }

    /**
     * Method Name: setMagicPower()
     * Description: Updates this mage's magic power.
     *
     * @param MagicPower the new magic power
     */
    public void setMagicPower(int MagicPower) {
        this.MagicPower = MagicPower;
    }

    /**
     * Method Name: toString()
     * Description: Creates a pipe-delimited representation of this mage.
     *
     * @return the mage's type, name, health, attack power, and magic power
     */
    @Override
    public String toString() {

        //Formatted for file output
        return this.returnType() + "|" + this.getName() + "|" 
        + this.getHealth() + "|" + this.getAttackPower() + "|" 
        + this.getMagicPower();
    }
}


