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
import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Main{
    public static Scanner scanner = new Scanner(System.in);
    public static TeamManager teamManager = new TeamManager();
    public static BattleManager battleManager = new BattleManager();

    /**
     * Method Name: main()
     * Description: Runs the game menu and dispatches the selected action.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args){
        int choice = 0;

        // Main game loop continues until the user chooses to quit
        while(choice != 7){
            displayMenu();
            System.out.print("Please enter your choice: ");
            try{
                choice = scanner.nextInt();

                // Keep asking until the menu selection is one of the 
                // listed options
                while(choice < 1 || choice > 7){
                    System.out.print("Please enter a valid choice: ");
                    choice = scanner.nextInt();
                }
            }
            catch(InputMismatchException e){
                System.out.println("Invalid input. Please enter a "
                + "number between 1 and 7.");
                scanner.nextLine(); // Clear the invalid input
                choice = 0; // Reset choice to continue the loop
            }
            scanner.nextLine();

            // Run the action that matches the user's menu selection
            if(choice == 1){
                viewTeam();
            }
            else if(choice == 2){
                teamManager.addTeamMember(scanner);
            }
            else if(choice ==3){
                battleOpponent();
            }
            else if(choice ==4){
                teamManager.saveTeam();
            }
            else if(choice ==5){
                teamManager.loadTeam();
            }
            else if(choice ==6){
                try{
                    removeCharacter();
                }
                catch(InputMismatchException e){
                    System.out.println(
                        "Invalid input. Please enter a number.");
                    scanner.nextLine(); // Clear the invalid input
                }
            }
            else if(choice ==7){
                System.out.println("Thank you for playing!");
            }
            

            System.out.println();
        }


    }

    /**
     * Method Name: displayMenu()
     * Description: Prints the available game menu options.
     */
    public static void displayMenu(){
        System.out.print("================================\n" +
                " MONSTER BATTLE ARENA\n" +
                "=================================\n" +
                "1. View team\n" +
                "2. Add character\n" +
                "3. Battle opponent\n" +
                "4. Save team\n" +
                "5. Load team\n" +
                "6. Remove character\n" +
                "7. Quit\n");
    }

    /**
     * Method Name: viewTeam()
     * Description: Prints each character currently on the team.
     */
    public static void viewTeam(){
        ArrayList<BattleCharacter> team = teamManager.getTeam();

        // Show a message instead of listing characters when the team is empty
        if(team.size() == 0){
            System.out.print("No teams to view");
        }

        // Print each character using its formatted string representation
        for (BattleCharacter character : team) {
            System.out.println(character);
        }
    }


    /**
     * Method Name: battleOpponent()
     * Description: Prompts the user to select a team member and 
     * starts a battle.
     */
    public static void battleOpponent(){
       ArrayList<BattleCharacter> team = teamManager.getTeam();

        // Stop if there are no characters available to enter a battle
        if (team.isEmpty()) {
            System.out.println("No characters available to battle.");
            return;
        }

        boolean hasLivingCharacter = false;
        for (BattleCharacter member : team) {
            if (member.getHealth() > 0) {
                hasLivingCharacter = true;
                break;
            }
        }

        // A battle cannot proceed if every team member has been defeated
        if (!hasLivingCharacter) {
            System.out.println("No living characters are available to battle.");
            return;
        }

        // Display team members with their indexes for the selection prompt
        for (int i = 0; i < team.size(); i++) {
            System.out.println(team.get(i).getName() + " " + i);
        }

        try{
            System.out.print("Choose a character to battle with: ");
            int userChoice = scanner.nextInt();

            // Reject indexes that do not refer to a team member
            while(userChoice < 0 || userChoice >= team.size()){
                System.out.print("Please enter a valid choice: ");
                userChoice = scanner.nextInt();
            }
            BattleCharacter character = team.get(userChoice);

            // Do not allow a defeated character to enter a battle
            while(character.getHealth() <= 0){
                System.out.println(
                    "This character is dead. "
                    + "Please choose another character.");
                System.out.print("Choose a character to battle with: ");
                userChoice = scanner.nextInt();
                while(userChoice < 0 || userChoice >= team.size()){
                    System.out.print("Please enter a valid choice: ");
                    userChoice = scanner.nextInt();
                }
                character = team.get(userChoice);
            }
            
            // Set the selected character and start the battle
            battleManager.setCharacter(character);
            battleManager.battle();
        }
        // Clear invalid text input so the next menu prompt can be read
        catch(InputMismatchException e){
            System.out.println("Invalid input. Please enter a number.");
            scanner.nextLine(); // Clear the invalid input
        }
    }

    /**
     * Method Name: removeCharacter()
     * Description: Prompts the user to select and remove a team member.
     */
    public static void removeCharacter(){
        ArrayList<BattleCharacter> team = teamManager.getTeam();
        if(team.size() == 0){
            System.out.print("No characters to remove");
    
        }
        else{
            // Display team members with their indexes for 
            // the selection prompt
            for (int i = 0; i < team.size(); i++) {
                System.out.println(team.get(i).getName() + " " + i);
            }
            try{
                System.out.print("Choose a character to remove: ");
                int userChoice = scanner.nextInt();

                // Reject indexes that do not refer to a team member
                while(userChoice < 0 || userChoice >= team.size()){
                    System.out.print("Please enter a valid choice: ");
                    userChoice = scanner.nextInt();
                }

                // Remove the selected character from the team's list
                BattleCharacter character = team.get(userChoice);
                team.remove(character);
                teamManager.setTeam(team);
                System.out.println(character.getName() + 
                " has been removed from the team.");
            }
            // Clear invalid text input so the next menu prompt can be read
            catch(InputMismatchException e){
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear the invalid input
            }
        }
    }

}