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
import java.util.ArrayList;
import java.util.Scanner;
import java.io.PrintWriter;
import java.io.FileNotFoundException;
import java.io.File;
import java.util.InputMismatchException;



public class TeamManager {
    private String type;
    private String name;
    private int health;
    private int attack;
    private int mana;
    private int defense;

    // Maximum number of characters that can be in the team
    final int MAX_TEAM = 10;
    private ArrayList<BattleCharacter> team 
        = new ArrayList<BattleCharacter>();

    /**
     * Method Name: TeamManager()
     * Description: Creates a team manager with an empty team.
     */
    public TeamManager() {
    }
    /**
     * Method Name: addTeamMember()
     * Description: Prompts for a character's details and 
     * adds the new mage or warrior to the team.
     *
     * @param scanner reads the character details entered by the user
     */
    public void addTeamMember(Scanner scanner) {

        // Check if the team is already full
        if (team.size() >= MAX_TEAM) {
            System.out.print("Team is currently full.");
        }

        // Prompt for character type, name, health, attack power,
        //  and special attribute (defense or mana)
        else {
            System.out.println(
                "Please enter your character (MAGE or WARRIOR): ");
            type = scanner.nextLine();
            while (!type.equalsIgnoreCase("mage") && 
            !type.equalsIgnoreCase("warrior")) {
                System.out.println("Please enter MAGE or WARRIOR: ");
                type = scanner.nextLine();
            }
            System.out.println("Please enter Character name: ");
            name = scanner.nextLine();

            System.out.println(
                "Please enter the character health amount (1-100): ");
            health = 0;
            while (health < 1 || health > 100) {
                try {
                    health = scanner.nextInt();
                    if (health < 1 || health > 100) {
                        System.out.println(
                            "Please enter a number between 1-100: ");
                    }
                } catch (InputMismatchException error) {
                    scanner.next();
                    System.out.println("Please enter a whole number.");
                }
            }

            System.out.println(
                "Please enter the amount of attack power (1-100): ");
            attack = 0;
            while (attack < 1 || attack > 100) {
                try {
                    attack = scanner.nextInt();
                    if (attack < 1 || attack > 100) {
                        System.out.println(
                            "Please enter a number between 1-100: ");
                    }
                } catch (InputMismatchException error) {
                    scanner.next();
                    System.out.println("Please enter a whole number.");
                }
            }

            if (type.equalsIgnoreCase("warrior")) {
                System.out.println(
                    "Please enter defense amount (1-20): ");
                defense = 0;
                while (defense < 1 || defense > 20) {
                    try {
                        defense = scanner.nextInt();
                        if (defense < 1 || defense > 20) {
                            System.out.println(
                                "Please enter a number between 1-20: ");
                        }
                    } catch (InputMismatchException error) {
                        scanner.next();
                        System.out.println("Please enter a whole number.");
                    }
                }
                team.add(new Warrior(name, health, attack, defense));
            } else {
                System.out.println(
                    "Please enter mana amount(1-20): ");
                mana = 0;
                while (mana < 1 || mana > 20) {
                    try {
                        mana = scanner.nextInt();
                        if (mana < 1 || mana > 20) {
                            System.out.println(
                                "Please enter a number between 1-20: ");
                        }
                    } catch (InputMismatchException error) {
                        scanner.next();
                        System.out.println("Please enter a whole number.");
                    }
                }
                team.add(new Mage(name, health, attack, mana));
            }

        }
    }

    /**
     * Method Name: saveTeam()
     * Description: Saves the current team to {@code Characters.txt}.
     */
    public void saveTeam() {

        // Save the team to a file
        try {
            PrintWriter output = new PrintWriter("Characters.txt");
            for (int i = 0; i < team.size(); i++) {
                output.println(team.get(i));
            }

            output.close();
            System.out.println("Team saved successfully.");
        } catch (FileNotFoundException error) {
            System.out.println("Could not save");
        }


    }


    /**
     * Method Name: loadTeam()
     * Description: Loads characters from 
     * {@code Characters.txt} and adds them to the team.
     */

    public void loadTeam() {

        try {
            Scanner fileInput = new Scanner(new File("Characters.txt"));
            while (fileInput.hasNext()) {

                // Read each line from the file, split it into parts, 
                // and create the appropriate character
                String line = fileInput.nextLine().trim();
                String[] parts = line.split("\\|");
                String type = parts[0];
                String name = parts[1];
                int health = Integer.parseInt(parts[2]);
                int attack = Integer.parseInt(parts[3]);
                int specialAttribute = Integer.parseInt(parts[4]);



                if (type.equalsIgnoreCase("warrior")) {
                    team.add(new Warrior(name, health, attack, 
                        specialAttribute));
                } else if (type.equalsIgnoreCase("mage")) {
                    team.add(new Mage(name, health, attack, 
                        specialAttribute));
                }
            }
            fileInput.close();
            System.out.println("Team loaded successfully.");
        } 
        catch (FileNotFoundException error) {
            System.out.println("No Team found");

        }
        catch (ArrayIndexOutOfBoundsException error) {
            System.out.println("ERROR: Data out of bounds");
        }
        catch (NumberFormatException error) {
            System.out.println("Invalid number format in the file.");
        }
    }

    /**
     * Method Name: getTeam()
     * Description: Gets the characters currently in the team.
     *
     * @return the list of team members
     */
    public ArrayList<BattleCharacter> getTeam() {
        return team;
    }

    /**
     * Method Name: setTeam()
     * Description: Replaces the current team with the supplied list.
     *
     * @param team the new list of team members
     */
    public void setTeam(ArrayList<BattleCharacter> team) {
        this.team = team;
    }
}


