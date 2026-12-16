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

import java.io.PrintWriter;
import java.util.Scanner;
import java.io.File;
import java.util.ArrayList;
import java.io.IOException;

public class Main{
    public static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args){
        int choice = 0;
        while(choice != 6){
            displayMenu();
            System.out.print("Please enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            if(choice ==1){
                ArrayList<BattleCharacter> team =
                if(team.size() == 0){
                    System.out.print("No teams to view");
                }
            }
            else if(choice == 2){
                TeamManager.addTeamMember(scanner);
            }
            else if(choice ==3){
                BattleManager.
            }
            else if(choice ==4){
                TeamManager.saveTeam();
            }
            else if(choice ==5){
                TeamManager.loadTeam();
            }
            else{
                System.out.println("Please enter a valid choice: ");
                choice = scanner.nextInt();
            }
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
                "6. Quit");
    }
    public void addCharacter(){
        TeamManager.addTeamMember(scanner);
    }

}