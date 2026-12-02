package lab6;

import java.util.Scanner;

/*Created on 30/11/2026
Created by Denys
Program description:
*/
public class VoidMethod {
    static Scanner keyboard = new Scanner(System.in);
    public static void myName (){
        System.out.println("Denys");



    }

    public static void main(String[] args) {
        System.out.println("What is your name?");
        String name = keyboard.next();
        System.out.println("Your name is " + name);
        for (int loop=1 ; loop <3; loop++){
           myName();
        }


    }//main
}//class
