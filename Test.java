package labs;
import java.text.DecimalFormat;
import java.util.Scanner;
/*Created on 09/11/2026
Created by Denys
Program description: coffee shop
*/
public class Test{
    public static void main(String[] args) {
        //Use Scanner for input and DecimalFormat to format the cost in euros.
        Scanner keyboard = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("€0.00");
        // Declare variable
        final double SMALL_COFFEE = 2.5, LARGE_COFFEE = 4;
        double total =0;
        int quantity;
        System.out.println("=====================================");
        System.out.println("        WELCOME TO JAVA CAFE    ");
        System.out.println("=====================================\n");
        //prompt user
        System.out.print("Enter number of coffee orders: ");
        quantity = keyboard.nextInt();// read in the value

        //For each order, asks the user to enter the coffee size (1 for Small, 2 for Large).
        for (int loop = 0; loop < quantity; loop++) {
            int choice;
            //Displays the cost of each coffee as it is entered.
            System.out.println("-------------------------------------");
            System.out.println(" Coffee " + (loop + 1));
            System.out.println("-------------------------------------");
            System.out.println("1 - Small Coffee  : " + df.format(SMALL_COFFEE));
            System.out.println("2 - Large Coffee  : " + df.format(LARGE_COFFEE));
            System.out.print("Enter your choice: ");
            choice = keyboard.nextInt();

            if (choice == 1) {
                System.out.println("You ordered a Small Coffee.");
                total += SMALL_COFFEE;
            }//if
            else {
                if (choice == 2) {
                    System.out.println("You ordered a Large Coffee.");
                    total += LARGE_COFFEE;
                }//else
                else {
                    System.out.println("Choice Invalid");
                }//
            }//else
        }//for

        System.out.println("=====================================");
        System.out.println("              RECEIPT               ");
        System.out.println("=====================================");
        System.out.println("Total cost = " + df.format(total));
        System.out.println(" Coffee number = " + quantity);
        System.out.println("=====================================");
        System.out.println("   THANK YOU — PLEASE COME AGAIN!");
        System.out.println("=====================================");
        //Calculates and displays the total cost of all coffee orders at the end.

    }//main
}//class
