package labs;
import java.util.Scanner;
import java.text.DecimalFormat;
public class CoffeeShop {
    public static void main(String[]args){
        Scanner keyboard =new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");
        final double SMALL=2.50,LARGE=4.00;
        final double LATTE=1.00,AMERICANO=0.50;
        double total=0;
        int quantity;
        System.out.println("=====Welcome=====");
        System.out.print("===How many coffees do you want? :  ");
        quantity= keyboard.nextInt();
        System.out.println("===You are ordering "+quantity+" coffee(s)===");
        for(int loop=0;loop<quantity;loop++){
            int type;
            System.out.println("Select Coffee type:");
            System.out.println("1 for Latte "+df.format(LATTE));
            System.out.println("2 for Americano "+df.format(AMERICANO));
            type = keyboard.nextInt();
            if(type==1){
                System.out.println("you ordered a latte");
                total=total+LATTE;
            }
            else{
                if(type==2){
                    System.out.println("you ordered a americano");
                    total=total+AMERICANO;
                }
                else{
                    System.out.println("ERORR");
                }
            }


        }//for

        for(int count=0;count<quantity;count++){
            int choice;
            System.out.println("now select size...");
            System.out.println("1 Small coffee " +df.format(SMALL)+"£");
            System.out.println("2 Large coffee " +df.format(LARGE)+"£");
            System.out.print("Enter your choice:");
            choice=keyboard.nextInt();
            if(choice==1){
                System.out.println("You've ordered a small coffee");
                total=total+SMALL;

            }//if
            else{
                if (choice==2){
                    System.out.println("You've ordered large coffee");
                    total=total+LARGE;
                }//if
                else{
                    System.out.println("ERORR");
                }
            }//else

        }//for
        System.out.println("======== Receipt ========");
        System.out.println("======== coffee(s) "+quantity+" ========");
        System.out.println("======== Total:"+df.format(total)+"£"+" ========");
        System.out.println("======== Thank you! ========");



    }//main
}//class
