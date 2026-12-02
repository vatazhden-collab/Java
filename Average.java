package labs;
import java.util.Scanner;
/*Created on 09/11/2026
Created by Denys
Program description: program that will calculate average
*/
public class Average {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner (System.in);
        int numOfValue,value;
        int total =0 ;
        System.out.println("How many numbers do you want to enter?:");
        numOfValue=keyboard.nextInt();
        for(int count =0; count<numOfValue;count++){
            System.out.println("Enter a value ");
            value=keyboard.nextInt();
            total = total+value;
        }

        int average = total/numOfValue;
        System.out.println("Average:"+average);


    }//main
}//class
