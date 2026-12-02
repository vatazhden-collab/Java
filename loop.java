package labs;

import java.text.DecimalFormat;
import java.util.Scanner;

public class loop {
    public static void main(String[] args) {
            //To do list
            //scanner
            Scanner keyboard = new Scanner(System.in);

            //Variables
            int numMarks; //stores how many marks the user wants to enter
            int mark; //stores each individual exam mark entered by user
            int sum = 0; //keeps a running total of all exams
            int average;//stores the final calculated average
            String grade;//stores the Pass/Merit/Distinction result

            //welcome message
            System.out.println("===============================");
        System.out.println("    STUDENT EXAM MARK");
        System.out.println("====================================");

            //prompt the exam marks the user wants to enter
        System.out.println("How many numbers of the exam mark:  ");
            numMarks= keyboard.nextInt();


            //loop that runs numMark
            for (int i =0; i <numMarks; i++) {
                System.out.println("Enter the mark" + (i + 1) + "---");
                mark = keyboard.nextInt();
                sum += mark; // add mark to total

                //calculate the average
                average = sum / numMarks;

                //grade based on the average
                if (average < 0 - 49) {
                    grade = "Fail";
                } else if (average < 50 - 59) {
                    grade = "Pass";
                } else if (average < 60 - 69) {
                    grade = "Merit";
                } else if (average < 70 - 100) {
                    grade = "Distinction";
                }//else if end

                //prompt the results
                if (average < 70 - 100) {
                    System.out.println("CONGRAGULATIONS !    You get a DISTINCTION");
                }
                if (average < 60 - 69) {
                    System.out.println("CONGRAGULATIONS !      You get a MERIT");

                    if (average < 50 - 59) {
                        System.out.println("CONGRAGUALTIONS !   You have PASSED");

                        if (average < 0 - 49) {
                            System.out.println("SORRY!     You have failed");

                        }//else
                    }
                }
            }


    }//main
}//class


