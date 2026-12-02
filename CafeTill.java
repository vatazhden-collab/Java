package labs;
import java.util.Scanner;
import java.text.DecimalFormat;
/*Created on 23/11/2026
Created by Denys
Program description:
*/
public class CafeTill {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        //finals
        final double COFFEE_PRICE = 2.5;
        final double SANDWICH_PRICE=4.75;
        final double MUFFIN_PRICE=2.25;
        final String DIVIDER=("==============================");
        final String SHOP_NAME=("  THE DAILY GRIND COFFEE SHOP");
        int completeOrders=0;

        // display euros
                DecimalFormat euros = new DecimalFormat("€0.00");
                //PRINT OUT TEXT FOR SHOP NAME AND PRICES
        System.out.println(DIVIDER);
        System.out.println(SHOP_NAME);
        System.out.println("\t\tCASHIER TILL");
        System.out.println(DIVIDER);
        //OUTER LOOP RUN ONE COMPLETE ORDER AT TIME
        //equalsIgnorCase accepts either uppercase for y
        String anotherOrder="Y";
        //outherloop
        while(anotherOrder.equalsIgnoreCase("Y")){
            int orderItems = 0 ;
            int dayItem=0;
            double dayTakings=0.00;
            double orderTotal = 0.00;
            //inner loop keep adding till 0 pressed
            while(true){
                System.out.println("Order"+(completeOrders+1));
                System.out.printf("%-16s %8s%n", "1. Coffee", euros.format(2.50));
                System.out.printf("%-16s %8s%n", "2. Sandwich", euros.format(4.75));
                System.out.printf("%-16s %8s%n", "3. Muffin", euros.format(2.25));
                System.out.println("0. Checkout");
                System.out.println("Enter product choice");
                int code = keyboard.nextInt();
                System.out.println("You entered " + code);
                if(code==0){
                    break;
                }
                String product;
                double unitPrice;
                //switch
                switch (code){
                    case 1:
                        product="Coffee";
                        unitPrice = COFFEE_PRICE;
                        break;

                    case 2:
                        product="Sandwich";
                        unitPrice = SANDWICH_PRICE;
                        break;
                    case 3:
                        product="Muffin";
                        unitPrice = MUFFIN_PRICE;
                        break;
                    default:
                        System.out.println("Invalid choice...Enter 1,2,3 or 0");
                        continue;

                }
                System.out.println("quantity for" + product+ ":");
                int quantity = keyboard.nextInt();
                while(quantity<1){
                    System.out.println("Please enter a quantity of 1 or more ");
                    quantity = keyboard.nextInt();

                }
                double lineTotal = unitPrice+quantity;
                orderTotal+= lineTotal;
                orderTotal+=quantity;

                System.out.println("Order so far");
                System.out.println("Product"+ product);
                System.out.println("Quantity "+quantity);
                System.out.println("price"+ euros.format(lineTotal));




            }//inner
            if(orderItems ==0 ){
                System.out.println("Order is empty ");

            }
            else{
                System.out.println("Chekout");
                System.out.println("Amount" + euros.format(orderTotal));
                double paid = keyboard.nextDouble();
                while (paid <orderTotal){
                    System.out.println("Payment is to low");
                    paid = keyboard.nextDouble();
                }
                double change = paid - orderTotal;
                System.out.println(SHOP_NAME);
                System  .out.println("Items"+orderItems);
                System.out.println("Total"+euros.format(orderTotal));
                System.out.println("paid"+euros.format(paid));
                System.out.println("change"+euros.format(change));


            }
            System.out.println("Another order?: Y/N");
            anotherOrder= keyboard.next();
            while (!anotherOrder.equalsIgnoreCase("Y") && !anotherOrder.equalsIgnoreCase("N")) {
                System.out.println("h");
            }




        }//outer


    }//main
}//class
