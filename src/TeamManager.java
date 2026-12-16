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
 * File Name: TeamManager.java
 * Description: Add a complete description of the file. This should be a
 * paragraph that gives a full description of the problem.

 * Method Name: methodName
 * Description: Add a complete description of the function.
 *
 * @param
 * @return describe what is returned from the method
 * (delete this if it is a void method)
 */

import java.util.ArrayList;
import java.util.Scanner;
import java.io.PrintWriter;
import java.io.FileNotFoundException;



public class TeamManager {
    String type;
    String name;
    int health;
    int attack;
    int mana;
    int defense;

    final int MAX_TEAM = 10;
    ArrayList<BattleCharacter> team = new ArrayList<BattleCharacter>();

    public TeamManager() {
    }
    /**
     * Method Name: addTeamMember()
     * Description: Allows the user to create a character to play with
     *
     * @param scanner
     */
    public void addTeamMember(Scanner scanner) {

        if (team.size() >= MAX_TEAM) {
            System.out.print("Team is currently full.");
        } else {
            System.out.println("Please enter your character (MAGE or WARRIOR): ");
            type = scanner.nextLine();
            while (!type.equalsIgnoreCase("mage") && !type.equalsIgnoreCase("warrior")) {
                System.out.println("Please enter MAGE or WARRIOR: ");
                type = scanner.nextLine();
            }
            System.out.println("Please enter Character name: ");
            name = scanner.nextLine();

            System.out.println("Please enter the character health amount (1-100): ");
            health = scanner.nextInt();
            while (health < 0 || health > 100) {
                System.out.println("Please enter a number between 1-100: ");
                health = scanner.nextInt();
            }
            System.out.println("Please enter the amount of attack power (1-100): ");
            attack = scanner.nextInt();
            while (attack < 0 || attack > 100) {
                System.out.println("Please enter a number between 1-100: ");
                attack = scanner.nextInt();
            }
            if (type.equals("warrior")) {
                System.out.println("Please enter defense amount (1-50): ");
                defense = scanner.nextInt();
                while (defense < 0 || defense > 50) {
                    System.out.println("Please enter a number between 1-50: ");
                    defense = scanner.nextInt();
                }
                team.add(new Warrior(type, name, health, attack, defense));
            } else {
                System.out.println("Please enter mana amount(1-50): ");
                mana = scanner.nextInt();
                while (mana < 0 || mana > 50) {
                    System.out.println("Please enter a number  between 1-50: ");
                    mana = scanner.nextInt();
                }
                team.add(new Mage(type, name, health, attack, mana));
            }

        }
    }
    /**
     * Method Name: saveTeam()
     * Description: Allows the user to save their characters
     */
    public void saveTeam() {
        try {
            PrintWriter output = new PrintWriter("Characters.txt");
            for (int i = 0; i < team.size(); i++) {

            }

            output.close();
        } catch (FileNotFoundException error) {
            System.out.println("Could not save");
        }


    }
    /**
     * Method Name: loadTeam()
     * Description: Allows the user to load their team from a file or load the ones they have saved
     *
     */

    public void loadTeam() {
        try {
            Scanner fileInput = new Scanner(new File("Characters.txt"));
            while (fileInput.hasNext()) {
                String type = fileInput.next();
                fileInput.next();
                int health = fileInput.nextInt();
                fileInput.next();
                int attack = fileInput.nextInt();
                fileInput.next();
                if (type.equalsIgnoreCase("warrior")) {
                    int defense = fileInput.nextInt();
                    fileInput.next();
                    team.add(new Warrior());
                } else if (type.equalsIgnoreCase("mage")) {
                    int mana = fileInput.nextInt();
                    fileInput.next();
                    team.add(new Mage());
                }
            }
            fileInput.close();
        } catch (FileNotFoundException error) {
            System.out.println("No Team found");

        }
    }
}


