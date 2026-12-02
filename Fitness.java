import java.text.DecimalFormat;
import java.util.Scanner;

public class Fitness {
    public static void main(String[] args) {
        //Scanner
        Scanner keyboard = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");
        int members = 0;
        int dayMinutes = 0;
        int dayActivities = 0;
        String anotherMember;
        do {
            int code, minutes;
            int totalMinutes = 0, activities = 0;
            //Set the exercise target to 60 minutes
            //final means this value cannot be changed
            final int TARGET = 60;

            if (activities > 0) {
                members = members + 1;
                dayMinutes = dayMinutes + totalMinutes;
                dayActivities = dayActivities + activities;
            }//if
            System.out.println("Another member? (Y/N): ");
            anotherMember = keyboard.next();



        do {
            System.out.println("\n---Fitness Activity Tracker---");
            System.out.println("1. Walking");
            System.out.println("2. Running");
            System.out.println("3. Cycling");
            System.out.println("4. Swimming");
            System.out.println("0. Finish session");
            System.out.println("Enter activity code: ");
            code = keyboard.nextInt();
            String activity = "";
            switch (code) {
                case 1:
                    activity = " Walking ";
                    break;
                case 2:
                    activity = " Running  ";
                    break;
                case 3:
                    activity = " Cycling ";
                    break;
                case 4:
                    activity = " Swimming  ";
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice");

            }//switch
            if (code >= 1 && code <= 4) {
                do {
                    System.out.println("Minutes for" + activity + ": ");
                    minutes = keyboard.nextInt();
                } while (minutes < 1);
                totalMinutes = totalMinutes + minutes;
                activities = activities + 1;//do

            }//if
        } while (code != 0);//do
        System.out.println("Activities: " + activities);
        System.out.println("Total minutes: " + totalMinutes);
        System.out.println("Members: " + members);
        if (totalMinutes >= TARGET) {
            System.out.println("Target achieved");
        } else {
            System.out.println("Minutes remaining:" + (TARGET - totalMinutes));
        }//if\else
        do {
            if (activities > 0) {
                members = members + 1;
                dayMinutes = dayMinutes + totalMinutes;
                dayActivities = dayActivities + activities;
            }//if
            System.out.println("Another member? (Y/N): ");
            anotherMember = keyboard.next();


        } while (anotherMember.equalsIgnoreCase("Y"));//do
    } while (anotherMember.equalsIgnoreCase("Y"));//do





        System.out.println("--- End of Day ---");
        System.out.println("Members: " + members);
        System.out.println("Activities: " + dayActivities);
        System.out.println("Minutes: "+ dayMinutes);
        if (members >0 ){
            double average = (double) dayMinutes / members;
            System.out.printf("Average: %.2f%n ",average);

        }//if






    }//main
}//class


