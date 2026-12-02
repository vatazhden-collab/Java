package labs;

import java.text.DecimalFormat;
import java.util.Scanner;


public class FitnessTracker {
    public static void main(String[] args) {

        // Create a Scanner to read input from the keyboard
        Scanner keyboard = new Scanner(System.in);

        // Set the decimal format to two decimal places
        DecimalFormat df = new DecimalFormat("0.00");

        // Set the exercise target to 60 minutes
        // final means this value cannot be changed
        final int TARGET = 60;

        // Declare variables to store the daily totals
        int members = 0;
        int dayMinutes = 0;
        int dayActivities = 0;

        // Store the user's answer for adding another member
        String anotherMember;

        // Start a loop to allow multiple members to use the programme
        do {

            // Declare variables for the activity code and minutes
            int code, minutes;

            // Reset the totals for each new member
            int totalMinutes = 0;
            int activities = 0;

            // Store the activity name and session summary
            String activity = "";
            String summary = "";

            // Repeat the activity menu until the user enters 0
            do {

                // Display the activity menu
                System.out.println("\n--- Fitness Activity Tracker ---");
                System.out.println("1. Walking");
                System.out.println("2. Running");
                System.out.println("3. Cycling");
                System.out.println("4. Swimming");
                System.out.println("0. Finish session");

                // Ask the user to choose an activity
                System.out.print("Enter activity code: ");
                code = keyboard.nextInt();

                // Use a switch statement to find the chosen activity
                switch (code) {
                    case 1:
                        activity = "Walking";
                        break;
                    case 2:
                        activity = "Running";
                        break;
                    case 3:
                        activity = "Cycling";
                        break;
                    case 4:
                        activity = "Swimming";
                        break;
                    case 0:
                        // Finish the current session
                        break;
                    default:
                        // Display an error if the code is invalid
                        System.out.println("Invalid choice");
                }

                // Check that the user has chosen a valid activity
                if (code >= 1 && code <= 4) {

                    // Repeat until the user enters valid minutes
                    do {
                        System.out.print("Enter minutes for "
                                + activity + ": ");
                        minutes = keyboard.nextInt();

                        // Check if the minutes are less than 1
                        if (minutes < 1) {
                            System.out.println("Invalid minutes");
                        }

                    } while (minutes < 1);

                    // Add the minutes to the member's total minutes
                    totalMinutes = totalMinutes + minutes;

                    // Increase the number of activities by 1
                    activities = activities + 1;

                    // Add the activity and minutes to the summary
                    summary = summary + activity + ": "
                            + minutes + " minutes\n";

                    // Confirm that the activity has been recorded
                    System.out.println("Activity recorded.");
                }

            } while (code != 0);

            // Check if the member has completed any activities
            if (activities > 0) {

                // Display the member's session summary
                System.out.println("\n--- Session Summary ---");
                System.out.print(summary);
                System.out.println("Activities completed: "
                        + activities);
                System.out.println("Total minutes: "
                        + totalMinutes);

                // Check if the member has reached the exercise target
                if (totalMinutes >= TARGET) {
                    System.out.println("Target achieved!");
                } else {

                    // Calculate and display the minutes still needed
                    System.out.println("Minutes remaining: "
                            + (TARGET - totalMinutes));
                }

                // Increase the number of members recorded
                members = members + 1;

                // Add the member's minutes to the daily total
                dayMinutes = dayMinutes + totalMinutes;

                // Add the member's activities to the daily total
                dayActivities = dayActivities + activities;

            } else {

                // Display a message if no activities were completed
                System.out.println("No activities recorded.");
            }

            // Ask if another member wants to use the programme
            System.out.print("\nAnother member? (Y/N): ");
            anotherMember = keyboard.next();

            // Repeat if the user enters uppercase Y or lowercase y
        } while (anotherMember.equalsIgnoreCase("Y"));

        // Display the end of day report
        System.out.println("\n--- End of Day Report ---");
        System.out.println("Members recorded: " + members);
        System.out.println("Total activities: " + dayActivities);
        System.out.println("Total exercise minutes: " + dayMinutes);

        // Check that at least one member has been recorded
        // This prevents division by zero
        if (members > 0) {

            // Calculate the average exercise minutes per member
            // Convert to double to allow a decimal answer
            double average = (double) dayMinutes / members;

            // Display the average to two decimal places
            System.out.println("Average minutes per member: "
                    + df.format(average));
        }

        // Display a message to show the programme has finished
        System.out.println("Programme closed.");

    }
}
