package labs;

import java.util.Scanner;

/*Created on 09/11/2026
Created by Denys
Program description:
*/
public class Divisor {
    public static void main(String[] args) {

        Scanner keyboard = new Scanner (System.in);

        int noOfNumber =0, total= 0 ;
        int start, finish,divisor;

        System.out.println("Enter the start number ");
        start = keyboard.nextInt();

        System.out.println("Enter the finish number ");
        finish = keyboard.nextInt();

        System.out.println("Enter the divisor number ");
        divisor = keyboard.nextInt();

        for (int count = start; count <= finish;count++){

            if (count % divisor==0){
                noOfNumber = noOfNumber +1;
                total = total + count;
                System.out.println(count);
            }//if
        }//for


    }//main
}//class
