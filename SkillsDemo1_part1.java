/*
Created by Denys
Created on 18/11/26
Program description: a program that will calculate the cost of ticket(s)
 */
import java.text.DecimalFormat;
import java.util.Scanner;
public class SkillsDemo1_part1 {
    public static void main(String[]args){
        // Scanners
        Scanner keyboard = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat();
        int quantity;
        final double ADULT=5,CHILD=3;
        double total=0;
        System.out.println("    ========================");
        System.out.println("====== Welcome to JavaRail ====== ");
        System.out.println("    ========================");
        System.out.print("Enter how many tickets do you want:");
        quantity= keyboard.nextInt();
        //for loop, asking user for what type of tickets they want
        for(int loop = 0; loop<quantity;loop++ ){
            System.out.println("=====================");
            System.out.println("   Ticket"+(loop+1));
            System.out.println("=====================");
            System.out.println("What type of ticket do you want?");
            System.out.println("Press 1 for Child ticket"+df.format(CHILD ));
            System.out.println("Press 2 for Adult ticket"+df.format(ADULT));
            int choice;
            choice= keyboard.nextInt();
            if (choice==1){
                System.out.println("You ordered child ticket ");
                total+=CHILD;

            }//if
            else{
                if( choice ==2){
                    System.out.println("You ordered adult ticket");
                    total+=ADULT;
                }//if
                else{
                    System.out.println("Choice is invalid");

                }//else
            }//else






        }//for
        //print out the recept with number of orders and  total
        System.out.println("==================");
        System.out.println("  === Recept ===");
        System.out.println("==================");
        System.out.println("Number of orders: "+quantity);
        System.out.println("==================");
        System.out.println("  Total = " + total +"$" );







    }//main
}//class