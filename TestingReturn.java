package lab6;

import java.util.Scanner;

/*Created on 30/11/2026
Created by Denys
Program description: return method -- return a value
*/
public class TestingReturn {
    public static String getName(){
        String name;
        name = keyboard.next();
        return "Your mame is "+name;
    }
    static Scanner keyboard = new Scanner(System.in);
    public static int getDimensions(){
        int dimension;
        dimension = keyboard.nextInt();
        return dimension;
    }//get dimensions

    public static void main(String[] args) {
        System.out.println("What are the room Dimensions? ");
        System.out.println("Dimensions = " + getDimensions());
        System.out.println("What are the bedroom Dimensions? ");
        System.out.println(" Bedroom Dimensions = " + getDimensions());
        System.out.println("What is your name?");
        System.out.println(getName());




    }//main
}//class
