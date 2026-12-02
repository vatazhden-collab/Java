import java.text.DecimalFormat;
import java.util.Scanner;

public class Test_DoLoop {
    public static void main(String[]args){
        Scanner keyboard = new Scanner(System.in);
        char response ;
        final int CORRECT_GUESS =(int)(Math.random()*10);
        int guess = 0,score=0;
        // prompt user for a guess
        do {
            for(int loop= 0 ; loop <3; loop ++){
                System.out  .println("Enter a guess 1-10: ");
                guess = keyboard.nextInt();
                score=score+1;
                if(guess== CORRECT_GUESS){
                    System.out.println(guess+" Correct");
                    break;

                }
                else if (guess<CORRECT_GUESS){
                    System.out.println(guess + "Wrong too low ");
                }
                else{
                    System.out.println(guess + "Wrong too high ");
                }

            }
            System.out.println("Your score " + score );
            System.out.println("Correct number was "+ CORRECT_GUESS);
            System.out.println("Play again? press (Y):");
            response=keyboard.next().charAt(0);









        }while((response=='y'||(response=='Y')));

    }//main
}//class

