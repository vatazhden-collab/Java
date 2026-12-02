package labs;

import java.text.DecimalFormat;
import java.util.Scanner;

public class CafeTill1 {
    public static void main(String[] args){
            Scanner keyboard = new Scanner(System.in);

            //€ prints currency - display €0.00
            DecimalFormat euros = new DecimalFormat("€0.00");


            //final means these prices stay fixed
            final double COFFEE_PRICE = 2.50;
            final double SANDWICH_PRICE = 4.75;
            final double MUFFIN_PRICE = 2.25;

            // FINAL IS SHOP NAM AND DIVIDER FOR GRAPHIC
            final String DIVIDER= "==============================";
            final String SHOP_NAME =" THE DAILY GRIND COFFEE SHOP";

            //variable  for order that happen inside the while
            int completedOrders = 0;
            int dayItem = 0;
            double dayTakings =0.00;

            // equalsIgnoreCase accepts either uppercase for Y or lowerCase y
            String anotherOrder= "Y";

            // uppercase for Y or lowerCase y

            //print out  text for the shop name and prices
            System.out.println(DIVIDER);
            System.out.println(SHOP_NAME);
            System.out.println("\t\tCASHIER TILL");
            System.out.println(DIVIDER);




            // outer loop - run one complete order at time
            while (anotherOrder.equalsIgnoreCase("Y")) {

                //these values start fressh every time a new order begins
                int orderItems = 0;
                double orderTotal = 0.00;

                // innerLoop - keep adding product until cashier select 0
                // while (true) repeat until break ends loop
                while (true) {

                    System.out.println("Order Number: " + (completedOrders + 1 + " ---"));

                    //order numbers
                    System.out.printf("%-16s %8s%n", "1. Coffee", euros.format(COFFEE_PRICE));
                    System.out.printf("%-16s %8s%n", "2. Sandwich", euros.format(SANDWICH_PRICE));
                    System.out.printf("%-16s %8s%n", "3. Muffin", euros.format(MUFFIN_PRICE));
                    System.out.println("0. Checkout");

                    //show order so far
                    System.out.print("Enter a product choice = ");
                    // print the enter product number
                    // read in code
                    int code = keyboard.nextInt();

                    if (code == 0) {

                        //stop the code running loop
                        break;
                    }//if

                    //variable to hold the details of selected product

                    String product;
                    double unitPrice;

                    //switch to compare the product for each case
                    switch (code) {
                        case 1:
                            product = "Coffee";
                            unitPrice = COFFEE_PRICE;
                            //stop the switch here and continue with the quantity prompt
                            break;

                        case 2:
                            product = "Sandwich";
                            unitPrice = SANDWICH_PRICE;
                            //stop the switch here and continue with the quantity prompt
                            break;

                        case 3:
                            product = "Muffin";
                            unitPrice = MUFFIN_PRICE;
                            //stop the switch here and continue with the quantity prompt
                            break;

                        // default handle the code with no matching case
                        default:
                            System.out.println("Invalid choice. Enter 0, 1, 2, or 3");
                            // skip the quantity prompt and go back to the menu
                            continue;
                    }//switch

                    System.out.print("Quantity for " + product + " : ");
                    int quantity = keyboard.nextInt();

                    // repeats the prompt util quanitity vaild

                    while (quantity < 1) {
                        System.out.print("Please enter a quantity of 1 or more: ");
                        quantity = keyboard.nextInt();
                    }//while loop for quantity

                    double lineTotal = unitPrice + quantity;
                    orderTotal += lineTotal;// better coding industry cosing standard
                    //orderTotal = orderItems+ lineTotal;// same as about but longer

                    orderTotal += quantity;


                    System.out.println("\nCustomer order So far ");
                    System.out.println("product: " + product);
                    System.out.println("quantity :" + quantity);
                    System.out.println("price so far :  " + euros.format(lineTotal));

                }////inner while Loop
                if (orderItems == 0) {
                    System.out.println("\nOrder is empty. No payment");
                }//
                else {
                    System.out.println("\n----Checkout---- =");
                    System.out.println("Amount due: " + euros.format(orderTotal));

                    double paid = keyboard.nextDouble();

                    while (paid < orderTotal) {
                        System.out.println("Payment is too low ");
                        System.out.println("Re enter the full amount received");
                        paid = keyboard.nextDouble();
                    }//while

                    // subtrack pay for tender
                    double change = paid - orderTotal;

                    // print receipt
                    System.out.println(DIVIDER);
                    System.out.println(SHOP_NAME);
                    System.out.println("\t\treceipt ");
                    System.out.println(DIVIDER);
                    System.out.println("item sold: " + orderItems);
                    System.out.println("item total: " + euros.format(orderTotal));
                    System.out.println("pay: " + euros.format(paid));
                    System.out.println("change: " + euros.format(change));
                    System.out.println(DIVIDER);
                    System.out.println("thank you");
                }// else
                System.out.print("\n start another order?: (Y/N)");
                anotherOrder = keyboard.next();

                while (!anotherOrder.equalsIgnoreCase("Y") && !anotherOrder.equalsIgnoreCase("N"))
                    System.out.println("Please enter Y or N");
                anotherOrder = keyboard.next();
            }//while another order


        } //// outer while loop




    }//main



