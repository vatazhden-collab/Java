package labs;

import java.text.DecimalFormat;

/*Created on 09/11/2026
Created by Denys
Program description:program tht converts pounds to kilo
*/
public class PoundsInKilo {
    public static void main(String[] args) {
        DecimalFormat df =new DecimalFormat("00.00");
        final double POUNDTOKILOS = 2.2;
        System.out.println("Kilograms"+"\t\t\t"+"Pounds");
        for (int count=5; count <=100; count+=5){
            System.out.println(count+ "\t\t\t"+df.format((count+POUNDTOKILOS)));

        }//for


    }//main
}//class
