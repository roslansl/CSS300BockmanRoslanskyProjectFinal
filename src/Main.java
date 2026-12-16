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
 * File Name: Main.java
 * Description: Add a complete description of the file. This should be a
 * paragraph that gives a full description of the problem.
 *
 *
 * References: include links to your references. At a minimum, you should always
 * reference the class textbook and the course notes.
 */
/**
 * Method Name: methodName
 * Description: Add a complete description of the function.
 *
 * @param describe the parameters for the method.
 * @return describe what is returned from the method
 * (delete this if it is a void method)
 */

import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Main{
    public static Scanner scanner = new Scanner(System.in);
    public static TeamManager teamManager = new TeamManager();
    public static BattleManager battleManager = new BattleManager();
    public static void main(String[] args){
        int choice = 0;
        while(choice != 7){
            displayMenu();
            System.out.print("Please enter your choice: ");
            try{
                choice = scanner.nextInt();
                while(choice < 1 || choice > 7){
                    System.out.print("Please enter a valid choice: ");
                    choice = scanner.nextInt();
                }
            }
            catch(InputMismatchException e){
                System.out.println("Invalid input. Please enter a number between 1 and 7.");
                scanner.nextLine(); // Clear the invalid input
                choice = 0; // Reset choice to continue the loop
            }
            scanner.nextLine();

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
                System.out.println("Thank you for playing!");
            }
            

            System.out.println();
        }


    }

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

    public static void viewTeam(){
        ArrayList<BattleCharacter> team = teamManager.getTeam();
        if(team.size() == 0){
            System.out.print("No teams to view");
        }
        for (BattleCharacter character : team) {
            System.out.println(character);
        }
    }


    public static void battleOpponent(){
       ArrayList<BattleCharacter> team = teamManager.getTeam();
                

        for (int i = 0; i < team.size(); i++) {
            
            System.out.println(team.get(i).getName() + " " + i);
            
        }

        try{
            System.out.print("Choose a character to battle with: ");
            int userChoice = scanner.nextInt();
            while(userChoice < 0 || userChoice >= team.size()){
                System.out.print("Please enter a valid choice: ");
                userChoice = scanner.nextInt();
            }
            BattleCharacter character = team.get(userChoice);

            while(character.getHealth() <= 0){
                System.out.println("This character is dead. Please choose another character.");
                System.out.print("Choose a character to battle with: ");
                System.out.print("Choose a character to battle with: ");
                userChoice = scanner.nextInt();
                while(userChoice < 0 || userChoice >= team.size()){
                    System.out.print("Please enter a valid choice: ");
                    userChoice = scanner.nextInt();
                }
                character = team.get(userChoice);
            }
            
            battleManager.setCharacter(character);
            battleManager.battle();
        }
        catch(InputMismatchException e){
            System.out.println("Invalid input. Please enter a number.");
            scanner.nextLine(); // Clear the invalid input
        }
    }

    public static void removeCharacter(){
        ArrayList<BattleCharacter> team = teamManager.getTeam();
        if(team.size() == 0){
            System.out.print("No characters to remove");
    
        }
        else{
            for (int i = 0; i < team.size(); i++) {
                System.out.println(team.get(i).getName() + " " + i);
            }
            try{
                System.out.print("Choose a character to remove: ");
                int userChoice = scanner.nextInt();
                while(userChoice < 0 || userChoice >= team.size()){
                    System.out.print("Please enter a valid choice: ");
                    userChoice = scanner.nextInt();
                }
                BattleCharacter character = team.get(userChoice);
                team.remove(character);
                teamManager.setTeam(team);
                System.out.println(character.getName() + " has been removed from the team.");
            }
            catch(InputMismatchException e){
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear the invalid input
            }
        }
    }

}