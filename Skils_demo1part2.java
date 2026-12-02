package labs;
//1 import libraries
//2. main method

// 3. Declare and initialise variables and constants.

//4. Start do-while loop.
//    - Reset individual totals and counters.
//      - Display customer/player number.
//      - Ask for quantity
//      - Display menu.

//    5. Start - for loop.
//       - Ask for choice.
//       - Read String and convert to int.
//       - Use if / else if / else.
//       - Perform calculations.
//       - Update counters and totals.
//       - Handle invalid choices.
//    6. End  -for loop.

//    7. Display individual results.

//    8. Update overall totals.

//    9. Ask to continue (Y/N).

//    10. Increase customer/player number if Y.

// 11. End do-while loop.

// 12. Display final summary.

// 14. End program.
import java.text.DecimalFormat;
import java.util.Scanner;

import static java.lang.System.out;

/*Created on 30/11/2026
Created by Denys
Program description:
*/
public class Skils_demo1part2 {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
                DecimalFormat euros = new DecimalFormat("€0.00");
                final double BASIC_WASH=8.00;
                final double PREMIUM_WASH=15.00;
                int quantity;
                int totalCar=0;
                int NumberOfCustumers=0;
                String startAgain ;
                do{
                    int carCount;
                    double bill;
                    out.println("Customer "+ NumberOfCustumers);
                    out.println("How many car need to be washed? ");
                    out.println("barry car ");
                    out.println("1. Basic car wash = " +BASIC_WASH);

                }








    }//main
}//class
