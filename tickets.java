package labs;

import java.text.DecimalFormat;
import java.util.Scanner;

/*Created on 09/11/2026
Created by Denys
Program description:ticket
*/
public class tickets {
    public static void main(String[] args) {
        //create a Scanner to communicate with keyboard input
        Scanner keyboard = new Scanner (System.in);
        DecimalFormat df = new DecimalFormat(".00");

        // prompt user for tickets
        //to do list
        //final value for ticket price child and adult
        final double adult=7.50;
        final double child = 4.00;
        //create quantity of tickets
        int quantity=0,numC,numA;
        double total=0;
        System.out.println("\t\t"+"Tickets");
        System.out.println("\t\t"+"Adult= 7.50£");
        System.out.println("\t\t"+"Child= 4.00£");
        /*System.out.println("Enter number of childs");
        numC=keyboard.nextInt();
        System.out.println("Enter number of adults");
        numA=keyboard.nextInt();*/
        System.out.println("Enter number of tickets");
        quantity= keyboard.nextInt();
        if (quantity <=0){
            System.out.println("Enter number more than zero!");

        }
        for(int ticket = 1; ticket <= quantity; ticket++ ){
            int choice;
            System.out.println("Adult ticket - press 1 ");
            System.out.println("Child ticket - press 2 ");
            System.out.println("Chose ticket type ");
            choice=keyboard.nextInt();
            if(choice==1){
                System.out.println("you ordered an Adult ticket...");
                total=total+adult;

            }
            else{ if(choice==2){
                System.out.println("You ordered an child ticket");
                total=total+adult;
                total=total+child;

            }
            else{
                System.out.println("ERORR");

            }

            }
            
        }
        System.out.println("======== Receipt ========");
        System.out.println("======== tickets =  "+quantity+" ========");
        System.out.println("======== Total:"+df.format(total)+"£"+" ========");
        System.out.println("======== Thank you! ========");


        //cost total tickets



    }//main
}//class
