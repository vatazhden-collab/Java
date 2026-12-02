package lab6;

import java.util.Scanner;

/*Created on 30/11/2026
Created by Denys
Program description:
*/
public class VolumeOfTheBox2 {
   static Scanner keyboard = new Scanner(System.in);
    public static int getNumber(){
        int answer;
        do {
            System.out.println("(in the range 1 -- 10 cm)");
            answer = keyboard.nextInt();
        }while ((answer<1) || (answer >10));
        return answer;
    }//return method

    public static void main(String[] args) {

        System.out.print("What is the colour of the box? ");
        String colour = keyboard.next();

        int height,length,width;
        System.out.print("What is the height of the box? ");
        height = keyboard.nextInt();
        System.out.print("What is the length of the box? ");
        length = keyboard.nextInt();
        System.out.print("What is the width of the box? ");
         width = keyboard.nextInt();

        int volume = width* length* height;
         System.out.println("A " + colour + " box measuring (in cm ) "+ "Length "+ length +"cm " +" Width "+ width + "cm " +" Height " + height +"cm "   );
        System.out.print("Volume of the box = " + volume+ " cm^3 ");



    }//main
}//class
